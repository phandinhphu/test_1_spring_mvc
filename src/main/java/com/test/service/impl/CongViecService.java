package com.test.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.test.model.CongViec;
import com.test.repository.ICongViecRepository;
import com.test.service.ICongViecService;

@Service
public class CongViecService implements ICongViecService {
	@Autowired
	private ICongViecRepository congViecRepository;

	@Override
	public List<CongViec> getAll() {
		return congViecRepository.getAll();
	}

}
