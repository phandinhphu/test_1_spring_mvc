package com.test.repository.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.test.dao.ICongViecDAO;
import com.test.model.CongViec;
import com.test.repository.ICongViecRepository;

@Repository
public class CongViecRepository implements ICongViecRepository {
	@Autowired
	private ICongViecDAO congViecDAO;

	@Override
	public List<CongViec> getAll() {
		return congViecDAO.getAll();
	}

}
