package com.test.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.test.model.Nganh;
import com.test.repository.INganhRepository;
import com.test.service.INganhService;

@Service
public class NganhService implements INganhService {
	@Autowired
	private INganhRepository nganhRepository;

	@Override
	public List<Nganh> getAll() {
		// TODO Auto-generated method stub
		return nganhRepository.getAll();
	}

}
