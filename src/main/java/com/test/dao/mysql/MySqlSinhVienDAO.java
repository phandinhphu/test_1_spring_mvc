package com.test.dao.mysql;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.test.dao.ISinhVienDAO;
import com.test.model.Nganh;
import com.test.model.SinhVien;

@Repository
public class MySqlSinhVienDAO implements ISinhVienDAO {
	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Override
	public void add(SinhVien sinhVien) {
		String sql = "INSERT INTO sinhvien (SoCMND, HoTen, Email, SoDT, DiaChi) VALUES (?, ?, ?, ?, ?)";

		jdbcTemplate.update(sql, sinhVien.getSoCMND(), sinhVien.getHoTen(), sinhVien.getEmail(), sinhVien.getSoDT(),
				sinhVien.getDiaChi());

	}

	@Override
	public List<SinhVien> search(String soCMND, String hoTen, String email, String soDT, String diaChi) {
		String sql = "SELECT * FROM sinhvien WHERE " + "SoCMND LIKE " + "'%" + "?" + "%' AND" + "HoTen LIKE " + "'%"
				+ "?" + "%' AND" + "Email LIKE " + "'%" + "?" + "%' AND" + "SoDT LIKE " + "'%" + "?" + "%' AND"
				+ "DiaChi LIKE " + "'%" + "?" + "%' AND";

		try {
			return jdbcTemplate.query(sql, new Object[] { soCMND, hoTen, email, soDT, diaChi },
					(rs, row) -> new SinhVien(soCMND, hoTen, email, soDT, diaChi));
		} catch (Exception e) {
			return null;
		}
	}

	@Override
	public List<SinhVien> getAll() {
		String sql = "SELECT * FROM sinhvien";

		return jdbcTemplate.query(sql, (rs, row) -> new SinhVien(rs.getString("SoCMND"), rs.getString("HoTen"),
				rs.getString("Email"), rs.getString("SoDT"), rs.getString("DiaChi")));
	}

}
