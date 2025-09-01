
package Assignment8;

import java.util.Scanner;

public class PhanCach {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap chuoi so: ");
        String s = sc.nextLine();

        StringBuilder sb = new StringBuilder(s);

        int dem = 0;
        for (int i = sb.length() - 1; i > 0; i--) {
            dem++;
            if (dem % 3 == 0) {
                sb.insert(i, ',');
            }
        }

        System.out.println("Ket qua: " + sb.toString());

       
    }
}

