package com.test.repository;

import java.util.List;

import com.test.model.SinhVien;

public interface ISinhVienRepository {
	List<SinhVien> getAll();
	void add(SinhVien sinhVien);
}
