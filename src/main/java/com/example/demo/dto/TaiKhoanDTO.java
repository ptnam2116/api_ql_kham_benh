package com.example.demo.dto;

public class TaiKhoanDTO {
    private int maTaiKhoan;
    private String emailDangNhap;
    private String vaiTro;
    private ThongTinTaiKhoanDTO thongTin;

    public TaiKhoanDTO() {
    }

    public TaiKhoanDTO(int maTaiKhoan, String emailDangNhap, String vaiTro, ThongTinTaiKhoanDTO thongTin) {
        this.maTaiKhoan = maTaiKhoan;
        this.emailDangNhap = emailDangNhap;
        this.vaiTro = vaiTro;
        this.thongTin = thongTin;
    }

    public int getMaTaiKhoan() {
        return maTaiKhoan;
    }

    public void setMaTaiKhoan(int maTaiKhoan) {
        this.maTaiKhoan = maTaiKhoan;
    }

    public String getEmailDangNhap() {
        return emailDangNhap;
    }

    public void setEmailDangNhap(String emailDangNhap) {
        this.emailDangNhap = emailDangNhap;
    }

    public String getVaiTro() {
        return vaiTro;
    }

    public void setVaiTro(String vaiTro) {
        this.vaiTro = vaiTro;
    }

    public ThongTinTaiKhoanDTO getThongTin() {
        return thongTin;
    }

    public void setThongTin(ThongTinTaiKhoanDTO thongTin) {
        this.thongTin = thongTin;
    }
}
