
package Assignment8;

import java.util.Scanner;

public class ChuanHoaTen {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap ho ten: ");
        String tenNhap = sc.nextLine();

        tenNhap = tenNhap.trim();
        String[] cacTu = tenNhap.split("\\s+");
        String ketQua = "";

        for (int i = 0; i < cacTu.length; i++) {
            String tu = cacTu[i];
            if (tu.length() > 0) {
                String tuChuan = tu.substring(0, 1).toUpperCase() + tu.substring(1).toLowerCase();
                ketQua += tuChuan;
                if (i < cacTu.length - 1) {
                    ketQua += " ";
                }
            }
        }

        System.out.println("Ho ten chuan hoa: " + ketQua);
   
    }
}
