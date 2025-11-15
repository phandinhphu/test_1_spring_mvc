package com.test.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.test.model.TotNghiep;
import com.test.repository.ITotNghiepRepository;
import com.test.service.ITotNghiepService;

@Service
public class TotNghiepService implements ITotNghiepService {
	@Autowired
	private ITotNghiepRepository totNghiepRepository;

	@Override
	public void addTotNghiep(TotNghiep totNghiep) {
		totNghiepRepository.add(totNghiep);
	}

}
