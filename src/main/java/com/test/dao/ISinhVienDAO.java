package com.test.dao;

import java.util.List;

import com.test.model.SinhVien;

public interface ISinhVienDAO {
	List<SinhVien> getAll();
	List<SinhVien> search(String soCMND, String hoTen, String email, String soDT, String diaChi);
	void add(SinhVien sinhVien);
}
