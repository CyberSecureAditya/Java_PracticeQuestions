package basic;

import java.lang.reflect.Type;
import java.util.Scanner;

public class ScannerInput_1 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String i = scan.nextLine();
        String d = scan.nextLine();
        String s = scan.nextLine();

        // Write your code here.

        System.out.println("String: " + s);
        System.out.println("Double: " + Double.parseDouble(d));
        System.out.println("Int: " + Integer.parseInt(i));
        System.out.println(i);
    }
}
