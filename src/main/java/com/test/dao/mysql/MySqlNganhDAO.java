package com.test.dao.mysql;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.test.dao.INganhDAO;
import com.test.model.Nganh;

@Repository
public class MySqlNganhDAO implements INganhDAO {
	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Override
	public List<Nganh> getAll() {
		String sql = "SELECT * FROM nganh";
		return jdbcTemplate.query(sql,
				(rs, row) -> new Nganh(rs.getInt("MaNganh"), rs.getString("TenNganh"), rs.getString("LoaiNganh")));
	}

}
