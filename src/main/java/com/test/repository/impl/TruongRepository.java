package com.test.repository.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.test.dao.ITruongDAO;
import com.test.model.Truong;
import com.test.repository.ITruongRepository;

@Repository
public class TruongRepository implements ITruongRepository {
	@Autowired
	private ITruongDAO truongDAO;
	
	@Override
	public List<Truong> getAll() {
		return truongDAO.getAll();
	}

}
