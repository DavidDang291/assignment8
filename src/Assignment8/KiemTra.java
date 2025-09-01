
package Assignment8;

import java.util.Arrays;
import java.util.Scanner;

public class KiemTra {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap chuoi thu nhat: ");
        String s1 = sc.nextLine();

        System.out.print("Nhap chuoi thu hai: ");
        String s2 = sc.nextLine();

        if (laAnagram(s1, s2)) {
            System.out.println("Hai chuoi la Anagram.");
        } else {
            System.out.println("Hai chuoi khong la Anagram.");
        }

        
    }

    public static boolean laAnagram(String a, String b) {
        a = a.toLowerCase();
        b = b.toLowerCase();

        char[] arr1 = a.toCharArray();
        char[] arr2 = b.toCharArray();

        Arrays.sort(arr1);
        Arrays.sort(arr2);

        return Arrays.equals(arr1, arr2);
    }
}

