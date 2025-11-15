package com.test.dao.mysql;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.test.dao.ITotNghiepDAO;
import com.test.model.TotNghiep;

@Repository
public class MySqlTotNghiepDAO implements ITotNghiepDAO {
	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Override
	public void add(TotNghiep totNghiep) {
		String sql = "INSERT INTO tot_nghiep (SoCMND, MaTruong, MaNganh, HeTN, NgayTN, LoaiTN) VALUES (?, ?, ?, ?, ?, ?)";

		jdbcTemplate.update(sql, totNghiep.getSoCMND(), totNghiep.getMaTruong(), totNghiep.getMaNganh(),
				totNghiep.getHeTN(), totNghiep.getNgayTN(), totNghiep.getLoaiTN());
	}

}
