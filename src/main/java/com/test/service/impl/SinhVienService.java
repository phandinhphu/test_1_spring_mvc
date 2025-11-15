package com.test.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.test.model.SinhVien;
import com.test.repository.ISinhVienRepository;
import com.test.service.ISinhVienService;

@Service
public class SinhVienService implements ISinhVienService {
	@Autowired
	private ISinhVienRepository sinhVienRepository;

	@Override
	public void addSinhVien(SinhVien sinhvien) {
		sinhVienRepository.add(sinhvien);
	}

	@Override
	public List<SinhVien> searchSinhVien(String soCMND, String hoTen, String email, String soDT, String diaChi) {
		List<SinhVien> sinhviens = sinhVienRepository.getAll();
		
		if (soCMND != "") {
			sinhviens = sinhviens.stream().filter(s -> s.getSoCMND().toLowerCase().contains(soCMND.toLowerCase())).toList();
		}
		
		if (hoTen != "") {
			sinhviens = sinhviens.stream().filter(s -> s.getHoTen().toLowerCase().contains(hoTen.toLowerCase())).toList();
		}
		
		if (email != "") {
			sinhviens = sinhviens.stream().filter(s -> s.getEmail().toLowerCase().contains(email.toLowerCase())).toList();
		}
		
		if (soDT != "") {
			sinhviens = sinhviens.stream().filter(s -> s.getSoDT().toLowerCase().contains(soDT.toLowerCase())).toList();
		}
		
		if (diaChi != "") {
			sinhviens = sinhviens.stream().filter(s -> s.getDiaChi().toLowerCase().contains(diaChi.toLowerCase())).toList();
		}
		
		return sinhviens;
	}

}
