package com.test.service;

import java.util.List;

import com.test.model.SinhVien;

public interface ISinhVienService {
	void addSinhVien(SinhVien sinhvien);
	List<SinhVien> searchSinhVien(String soCMND, String hoTen, String email, String soDT, String diaChi);
}
