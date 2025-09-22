package Methods;

import java.util.Scanner;

public class without_StaticFun {
    public int Mul(int a, int b){
        return a*b;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        without_StaticFun obj = new without_StaticFun();
        System.out.println("Enter first Number is :");
        int num1=sc.nextInt();
        System.out.println("Enter first Number is :");
        int num2=sc.nextInt();
        System.out.println("Result is: "+obj.Mul(num1,num2));

    }
}
