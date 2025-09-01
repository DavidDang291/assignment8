package Assignment8;

import java.util.Scanner;

public class VietTat {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap cum tu: ");
        String cum = sc.nextLine();

        String[] cacTu = cum.split(" ");

        String kq = "";

        for (int i = 0; i < cacTu.length; i++) {
            if (cacTu[i].length() > 0) {
                char c = cacTu[i].charAt(0);
                kq += Character.toUpperCase(c);
            }
        }

        System.out.println("Tu viet tat: " + kq);

    }
}
