package com.test.repository.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.test.dao.ISinhVienDAO;
import com.test.model.SinhVien;
import com.test.repository.ISinhVienRepository;

@Repository
public class SinhVienRepository implements ISinhVienRepository {
	@Autowired
	private ISinhVienDAO sinhVienDAO;

	@Override
	public void add(SinhVien sinhVien) {
		sinhVienDAO.add(sinhVien);
	}

	@Override
	public List<SinhVien> getAll() {
		return sinhVienDAO.getAll();
	}

}
