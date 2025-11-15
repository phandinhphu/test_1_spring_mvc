package com.test.model;

import java.sql.Date;

public class CongViec {
	private String SoCMND;
	private Date ngayVaoCongTy;
	private int maNganh;
	private String tenCongViec;
	private String tenCongTy;
	private String diaChiCongTy;
	private float thoiGianLamViec;

	public CongViec(String soCMND, Date ngayVaoCongTy, int maNganh, String tenCongViec, String tenCongTy,
			String diaChiCongTy, float thoiGianLamViec) {
		super();
		SoCMND = soCMND;
		this.ngayVaoCongTy = ngayVaoCongTy;
		this.maNganh = maNganh;
		this.tenCongViec = tenCongViec;
		this.tenCongTy = tenCongTy;
		this.diaChiCongTy = diaChiCongTy;
		this.thoiGianLamViec = thoiGianLamViec;
	}

	public String getSoCMND() {
		return SoCMND;
	}

	public void setSoCMND(String soCMND) {
		SoCMND = soCMND;
	}

	public Date getNgayVaoCongTy() {
		return ngayVaoCongTy;
	}

	public void setNgayVaoCongTy(Date ngayVaoCongTy) {
		this.ngayVaoCongTy = ngayVaoCongTy;
	}

	public int getMaNganh() {
		return maNganh;
	}

	public void setMaNganh(int maNganh) {
		this.maNganh = maNganh;
	}

	public String getTenCongViec() {
		return tenCongViec;
	}

	public void setTenCongViec(String tenCongViec) {
		this.tenCongViec = tenCongViec;
	}

	public String getTenCongTy() {
		return tenCongTy;
	}

	public void setTenCongTy(String tenCongTy) {
		this.tenCongTy = tenCongTy;
	}

	public String getDiaChiCongTy() {
		return diaChiCongTy;
	}

	public void setDiaChiCongTy(String diaChiCongTy) {
		this.diaChiCongTy = diaChiCongTy;
	}

	public float getThoiGianLamViec() {
		return thoiGianLamViec;
	}

	public void setThoiGianLamViec(float thoiGianLamViec) {
		this.thoiGianLamViec = thoiGianLamViec;
	}

}
