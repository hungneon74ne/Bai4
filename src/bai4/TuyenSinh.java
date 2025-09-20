/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bai4;

import java.util.ArrayList;
import java.util.Scanner;

class TuyenSinh {
    private ArrayList<ThiSinh> dsThiSinh_313 = new ArrayList<>();
    private Scanner sc_313 = new Scanner(System.in);

    // Nhap thong tin thi sinh
    public void nhapThiSinh_313() {
        System.out.println("Chon khoi (A/B/C): ");
        String khoi = sc_313.nextLine().toUpperCase();

        System.out.print("Nhap so bao danh: ");
        String soBD = sc_313.nextLine();
        System.out.print("Nhap ho ten: ");
        String hoTen = sc_313.nextLine();
        System.out.print("Nhap dia chi: ");
        String diaChi = sc_313.nextLine();
        System.out.print("Nhap dien uu tien: ");
        String uuTien = sc_313.nextLine();

        ThiSinh ts_313 = null;
        switch (khoi) {
            case "A":
                ts_313 = new ThiSinhKhoiA(soBD, hoTen, diaChi, uuTien);
                break;
            case "B":
                ts_313 = new ThiSinhKhoiB(soBD, hoTen, diaChi, uuTien);
                break;
            case "C":
                ts_313 = new ThiSinhKhoiC(soBD, hoTen, diaChi, uuTien);
                break;
            default:
                System.out.println("Khoi khong hop le!");
                return;
        }

        dsThiSinh_313.add(ts_313);
        System.out.println("Da them thi sinh!\n");
    }

    // Hien thi thong tin mot thi sinh theo soBD
    public void hienThiTheoSoBD_313(String soBD) {
        boolean found = false;
        for (ThiSinh ts : dsThiSinh_313) {
            if (ts.getSoBD().equalsIgnoreCase(soBD)) {
                ts.hienThi();
                found = true;
            }
        }
        if (!found) {
            System.out.println("Khong tim thay thi sinh voi so BD: " + soBD);
        }
    }

    // Hien thi tat ca thi sinh
    public void hienThiTatCa_313() {
        for (ThiSinh ts : dsThiSinh_313) {
            ts.hienThi();
            System.out.println("-----------------");
        }
    }
}
