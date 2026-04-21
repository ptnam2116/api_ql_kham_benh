package com.example.demo.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "BenhNhan")

public class BenhNhan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int maBenhNhan;

    private String hoTen;

    private Date ngaySinh;

    private String gioiTinh;

    private String soDienThoai;

    private String diaChi;

    private String quanHeVoiTaiKhoan;

    @ManyToOne
    @JoinColumn(name = "maTaiKhoan", referencedColumnName = "maTaiKhoan")
    private TaiKhoan taiKhoan;

    public BenhNhan() {
    }

    public BenhNhan(int maBenhNhan, String hoTen, Date ngaySinh, String gioiTinh, String soDienThoai, String diaChi, String quanHeVoiTaiKhoan, TaiKhoan taiKhoan) {
        this.maBenhNhan = maBenhNhan;
        this.hoTen = hoTen;
        this.ngaySinh = ngaySinh;
        this.gioiTinh = gioiTinh;
        this.soDienThoai = soDienThoai;
        this.diaChi = diaChi;
        this.quanHeVoiTaiKhoan = quanHeVoiTaiKhoan;
        this.taiKhoan = taiKhoan;
    }

    public int getMaBenhNhan() {
        return maBenhNhan;
    }

    public void setMaBenhNhan(int maBenhNhan) {
        this.maBenhNhan = maBenhNhan;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public Date getNgaySinh() {
        return ngaySinh;
    }

    public void setNgaySinh(Date ngaySinh) {
        this.ngaySinh = ngaySinh;
    }

    public String getGioiTinh() {
        return gioiTinh;
    }

    public void setGioiTinh(String gioiTinh) {
        this.gioiTinh = gioiTinh;
    }

    public String getSoDienThoai() {
        return soDienThoai;
    }

    public void setSoDienThoai(String soDienThoai) {
        this.soDienThoai = soDienThoai;
    }

    public String getDiaChi() {
        return diaChi;
    }

    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }

    public String getQuanHeVoiTaiKhoan() {
        return quanHeVoiTaiKhoan;
    }

    public void setQuanHeVoiTaiKhoan(String quanHeVoiTaiKhoan) {
        this.quanHeVoiTaiKhoan = quanHeVoiTaiKhoan;
    }

    public TaiKhoan getTaiKhoan() {
        return taiKhoan;
    }

    public void setTaiKhoan(TaiKhoan taiKhoan) {
        this.taiKhoan = taiKhoan;
    }
}
