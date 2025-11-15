package com.test.dao.mysql;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.test.dao.ITruongDAO;
import com.test.model.Truong;

@Repository
public class MySqlTruongDAO implements ITruongDAO {
	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Override
	public List<Truong> getAll() {
		String sql = "SELECT * FROM truong";
		return jdbcTemplate.query(sql, (rs, row) -> new Truong(rs.getInt("MaTruong"), rs.getString("TenTruong"),
				rs.getString("DiaChi"), rs.getString("SoDT")));
	}
}
