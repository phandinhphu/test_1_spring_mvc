package com.test.dao.mysql;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.test.dao.ICongViecDAO;
import com.test.model.CongViec;

@Repository
public class MySqlCongViecDAO implements ICongViecDAO {
	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Override
	public List<CongViec> getAll() {
		String sql = "SELECT * FROM cong_viec";

		return jdbcTemplate.query(sql,
				(rs, row) -> new CongViec(rs.getString("SoCMND"), rs.getDate("NgayVaoCongTy"), rs.getInt("MaNganh"),
						rs.getString("TenCongViec"), rs.getString("TenCongTy"), rs.getString("DiaChiCongTy"),
						rs.getFloat("ThoiGianLamViec")));
	}

}
