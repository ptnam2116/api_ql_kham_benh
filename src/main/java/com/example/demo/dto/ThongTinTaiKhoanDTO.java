package com.example.demo.dto;

public class ThongTinTaiKhoanDTO {
    private String hoTen;
    private String soDienThoai;

    public ThongTinTaiKhoanDTO() {
    }

    public ThongTinTaiKhoanDTO(String hoTen, String soDienThoai) {
        this.hoTen = hoTen;
        this.soDienThoai = soDienThoai;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public String getSoDienThoai() {
        return soDienThoai;
    }

    public void setSoDienThoai(String soDienThoai) {
        this.soDienThoai = soDienThoai;
    }
}
