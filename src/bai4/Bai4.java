/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bai4;

import java.util.Scanner;

/**
 *
 * @author LE VIET HUNG
 */
public class Bai4 {1

  public static void main(String[] args) {
        TuyenSinh ts_313 = new TuyenSinh();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Nhap thi sinh");
            System.out.println("2. Hien thi tat ca");
            System.out.println("3. Tim kiem theo so bao danh");
            System.out.println("0. Thoat");
            System.out.print("Chon: ");
            int chon = Integer.parseInt(sc.nextLine());

            switch (chon) {
                case 1:
                    ts_313.nhapThiSinh_313();
                    break;
                case 2:
                    ts_313.hienThiTatCa_313();
                    break;
                case 3:
                    System.out.print("Nhap so BD can tim: ");
                    String soBD = sc.nextLine();
                    ts_313.hienThiTheoSoBD_313(soBD);
                    break;
                case 0:
                    System.out.println("Thoat chuong trinh.");
                    return;
                default:
                    System.out.println("Lua chon khong hop le!");
            }
        }
    }
}
