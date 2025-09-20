/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bai4;

class ThiSinh {
    private String soBD;
    private String hoTen;
    private String diaChi;
    private String uuTien;

    public ThiSinh(String soBD, String hoTen, String diaChi, String uuTien) {
        this.soBD = soBD;
        this.hoTen = hoTen;
        this.diaChi = diaChi;
        this.uuTien = uuTien;
    }

    public String getSoBD() {
        return soBD;
    }

    public void hienThi() {
        System.out.println("So BD: " + soBD +
                           ", Ho ten: " + hoTen +
                           ", Dia chi: " + diaChi +
                           ", Uu tien: " + uuTien);
    }
}
