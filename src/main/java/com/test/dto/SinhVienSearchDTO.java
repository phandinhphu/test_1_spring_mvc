package com.test.dto;

import java.sql.Date;

public class SinhVienSearchDTO {
	private String soCMND;
	private String hoTen;
	private int maTruong;
	private int maNganhTN;
	private int maNganhCT;
	private String tenCongTy;
	private Date thoiGianLamViec;

	public SinhVienSearchDTO(String soCMND, String hoTen, int maTruong, int maNganhTN, int maNganhCT, String tenCongTy,
			Date thoiGianLamViec) {
		super();
		this.soCMND = soCMND;
		this.hoTen = hoTen;
		this.maTruong = maTruong;
		this.maNganhTN = maNganhTN;
		this.maNganhCT = maNganhCT;
		this.tenCongTy = tenCongTy;
		this.thoiGianLamViec = thoiGianLamViec;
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

	public int getMaTruong() {
		return maTruong;
	}

	public void setMaTruong(int maTruong) {
		this.maTruong = maTruong;
	}

	public int getMaNganhTN() {
		return maNganhTN;
	}

	public void setMaNganhTN(int maNganhTN) {
		this.maNganhTN = maNganhTN;
	}

	public int getMaNganhCT() {
		return maNganhCT;
	}

	public void setMaNganhCT(int maNganhCT) {
		this.maNganhCT = maNganhCT;
	}

	public String getTenCongTy() {
		return tenCongTy;
	}

	public void setTenCongTy(String tenCongTy) {
		this.tenCongTy = tenCongTy;
	}

	public Date getThoiGianLamViec() {
		return thoiGianLamViec;
	}

	public void setThoiGianLamViec(Date thoiGianLamViec) {
		this.thoiGianLamViec = thoiGianLamViec;
	}

}
