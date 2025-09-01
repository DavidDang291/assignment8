package Assignment8;

import java.util.Scanner;

public class TimTu {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap cau: ");
        String cau = sc.nextLine();

        String[] cacTu = cau.split(" ");

        String dai = "";
        int doDai = 0;

        for (int i = 0; i < cacTu.length; i++) {
            if (cacTu[i].length() > doDai) {
                doDai = cacTu[i].length();
                dai = cacTu[i];
            }
        }

        System.out.println("Tu dai nhat: " + dai);

    }
}
