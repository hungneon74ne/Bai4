/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bai4;
class ThiSinhKhoiC extends ThiSinh {
    public ThiSinhKhoiC(String soBD, String hoTen, String diaChi, String uuTien) {
        super(soBD, hoTen, diaChi, uuTien);
    }

    @Override
    public void hienThi() {
        super.hienThi();
        System.out.println("Khoi thi: C (Van, Su, Dia)");
    }
}