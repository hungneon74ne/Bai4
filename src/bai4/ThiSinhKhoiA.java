/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bai4;

class ThiSinhKhoiA extends ThiSinh {
    public ThiSinhKhoiA(String soBD, String hoTen, String diaChi, String uuTien) {
        super(soBD, hoTen, diaChi, uuTien);
    }

    @Override
    public void hienThi() {
        super.hienThi();
        System.out.println("Khoi thi: A (Toan, Ly, Hoa)");
    }
}