package com.test.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.test.dto.SinhVienDTO;
import com.test.model.*;
import com.test.service.*;

@Controller
@RequestMapping("/student")
public class SinhVienController {
	@Autowired
	private INganhService nganhService;
	@Autowired
	private ITruongService truongService;
	@Autowired
	private ISinhVienService sinhVienService;
	@Autowired
	private ITotNghiepService totNghiepService;
	
	@GetMapping
	public String showForm(Model model) {
		model.addAttribute("truongs", truongService.getAll());
		model.addAttribute("nganhs", nganhService.getAll());
		
		return "sinhvien/form-add";
	}
	
	@GetMapping("/form-1")
	public String search1(
			@RequestParam(value = "soCMND", defaultValue = "") String soCMND,
			@RequestParam(value = "hoTen", defaultValue = "") String hoTen,
			@RequestParam(value = "email", defaultValue = "") String email,
			@RequestParam(value = "soDT", defaultValue = "") String soDT,
			@RequestParam(value = "diaChi", defaultValue = "") String diaChi,
			Model model
			) {
		System.out.println(soCMND + hoTen + email + soDT + diaChi);
		
		List<SinhVien> sinhviens = sinhVienService.searchSinhVien(soCMND, hoTen, email, soDT, diaChi);
		
		model.addAttribute("sinhviens", sinhviens);
		
		return "sinhvien/form-1";
	}
	
	@GetMapping("/form-2")
	public String search2(
			@RequestParam(value = "soCMND", defaultValue = "") String soCMND,
			@RequestParam(value = "tenCongTy", defaultValue = "") String tenCongTy,
			Model model
			) {
		
		
		return "sinhvien/form-2";
	}
	
	@PostMapping("/save")
	public String saveStudent(@ModelAttribute SinhVienDTO sinhVien, RedirectAttributes redirectAttributes) {
		if (sinhVien.getNgayTN().after(new java.util.Date())) {
			redirectAttributes.addFlashAttribute("error", 
					"Ngày tốt nghiệp không hợp lệ!");
			
			return "redirect:/student";
		}
		
		SinhVien newSv = new SinhVien(sinhVien.getSoCMND(), sinhVien.getHoTen(), sinhVien.getEmail(), sinhVien.getSoDT(), sinhVien.getDiaChi());
		TotNghiep newTn = new TotNghiep(sinhVien.getSoCMND(), sinhVien.getMaTruong(), sinhVien.getMaNganh(), sinhVien.getHeTN(), sinhVien.getNgayTN(), sinhVien.getLoaiTN());
		
		sinhVienService.addSinhVien(newSv);
		totNghiepService.addTotNghiep(newTn);
		
		redirectAttributes.addFlashAttribute("success", 
				"Tạo thành công!");
		
		return "redirect:/student";
	}
}
