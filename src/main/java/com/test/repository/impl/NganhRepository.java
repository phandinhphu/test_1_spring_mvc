package com.test.repository.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.test.dao.INganhDAO;
import com.test.model.Nganh;
import com.test.repository.INganhRepository;

@Repository
public class NganhRepository implements INganhRepository {
	@Autowired
	private INganhDAO nganhDAO;
	
	@Override
	public List<Nganh> getAll() {
		return nganhDAO.getAll();
	}

}
