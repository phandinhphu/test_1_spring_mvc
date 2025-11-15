package com.test.repository.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.test.dao.ITotNghiepDAO;
import com.test.model.TotNghiep;
import com.test.repository.ITotNghiepRepository;

@Repository
public class TotNghiepRepository implements ITotNghiepRepository {
	@Autowired
	private ITotNghiepDAO totNghiepDAO;

	@Override
	public void add(TotNghiep totNghiep) {
		totNghiepDAO.add(totNghiep);
	}

}
