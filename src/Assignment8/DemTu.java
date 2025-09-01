
package Assignment8;

import java.util.Scanner;

public class DemTu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap chuoi: ");
        String s = sc.nextLine();

        s = s.trim();

        if (s.length() == 0) {
            System.out.println("So tu trong chuoi la: 0");
        } else {
            String[] arr = s.split("\\s+");
            System.out.println("So tu trong chuoi la: " + arr.length);
        }

        sc.close();
    }
}

