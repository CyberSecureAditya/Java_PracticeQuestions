package Methods;

import java.util.Scanner;

public class fun_AddTwoNum {
    public static int Add(int a, int b){
        return a+b;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a Number First : ");
        int num1 = input.nextInt();
        System.out.println("Enter a Number First : ");
        int num2 = input.nextInt();
        System.out.println("Result is : "+Add(num1,num2));
    }
}
