package com.test.dto;

import java.sql.Date;

public class SinhVienDTO {
	private String soCMND;
	private String hoTen;
	private String email;
	private String soDT;
	private String diaChi;
	private int maTruong;
	private int maNganh;
	private int heTN;
	private Date ngayTN;
	private String loaiTN;

	public SinhVienDTO(String soCMND, String hoTen, String email, String soDT, String diaChi, int maTruong, int maNganh,
			int heTN, Date ngayTN, String loaiTN) {
		super();
		this.soCMND = soCMND;
		this.hoTen = hoTen;
		this.email = email;
		this.soDT = soDT;
		this.diaChi = diaChi;
		this.maTruong = maTruong;
		this.maNganh = maNganh;
		this.heTN = heTN;
		this.ngayTN = ngayTN;
		this.loaiTN = loaiTN;
	}

	public String getSoCMND() {
		return soCMND;
	}

	public void setSoCMND(String soCMND) {
		this.soCMND = soCMND;
	}

	public String getHoTen() {
		return hoTen;
	}

	public void setHoTen(String hoTen) {
		this.hoTen = hoTen;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getSoDT() {
		return soDT;
	}

	public void setSoDT(String soDT) {
		this.soDT = soDT;
	}

	public String getDiaChi() {
		return diaChi;
	}

	public void setDiaChi(String diaChi) {
		this.diaChi = diaChi;
	}

	public int getMaTruong() {
		return maTruong;
	}

	public void setMaTruong(int maTruong) {
		this.maTruong = maTruong;
	}

	public int getMaNganh() {
		return maNganh;
	}

	public void setMaNganh(int maNganh) {
		this.maNganh = maNganh;
	}

	public int getHeTN() {
		return heTN;
	}

	public void setHeTN(int heTN) {
		this.heTN = heTN;
	}

	public Date getNgayTN() {
		return ngayTN;
	}

	public void setNgayTN(Date ngayTN) {
		this.ngayTN = ngayTN;
	}

	public String getLoaiTN() {
		return loaiTN;
	}

	public void setLoaiTN(String loaiTN) {
		this.loaiTN = loaiTN;
	}

}
