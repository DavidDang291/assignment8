
package Assignment8;
import java.util.Scanner;

public class NenChuoi {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap chuoi: ");
        String s = sc.nextLine();

        StringBuilder ketQua = new StringBuilder();

        int dem = 1;
        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) == s.charAt(i - 1)) {
                dem++;
            } else {
                ketQua.append(s.charAt(i - 1));
                ketQua.append(dem);
                dem = 1;
            }
        }

        if (s.length() > 0) {
            ketQua.append(s.charAt(s.length() - 1));
            ketQua.append(dem);
        }

        System.out.println("Chuoi da nen: " + ketQua.toString());

        sc.close();
    }
}
