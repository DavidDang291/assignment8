
package Assignment8;
import java.util.Scanner;

public class Tach {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap URL: ");
        String url = sc.nextLine();

        int viTri1 = url.indexOf("://");
        String protocol = url.substring(0, viTri1);

        int viTri2 = url.indexOf("/", viTri1 + 3);
        String domain = "";
        String path = "";

        if (viTri2 == -1) {
            domain = url.substring(viTri1 + 3);
            path = "";
        } else {
            domain = url.substring(viTri1 + 3, viTri2);
            path = url.substring(viTri2);
        }

        System.out.println("Protocol: " + protocol);
        System.out.println("Domain: " + domain);
        System.out.println("Path: " + path);

        
    }
}

