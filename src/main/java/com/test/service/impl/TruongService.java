package com.test.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.test.model.Truong;
import com.test.repository.ITruongRepository;
import com.test.service.ITruongService;

@Service
public class TruongService implements ITruongService {
	@Autowired
	private ITruongRepository truongRepository;

	@Override
	public List<Truong> getAll() {
		return truongRepository.getAll();
	}
	
}
