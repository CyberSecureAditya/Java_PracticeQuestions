package Methods;

import java.util.Scanner;

public class Greeting {
    public static String greet(String name){
        return name;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your Name is : ");
        String name= sc.nextLine();
        String User = greet(name);
        System.out.println("Hello, "+User);
    }
}
