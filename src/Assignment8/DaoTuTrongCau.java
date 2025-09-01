
package Assignment8;

import java.util.Scanner;

public class DaoTuTrongCau {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap cau: ");
        String cau = sc.nextLine();  

        String[] mangTu = cau.split(" "); 

        StringBuilder cauMoi = new StringBuilder();

    
        for (int i = mangTu.length - 1; i >= 0; i--) {
            cauMoi.append(mangTu[i]);
            if (i != 0) {
                cauMoi.append(" ");
            }
        }

        System.out.println("Cau dao nguoc: " + cauMoi.toString());

        
    }
}
