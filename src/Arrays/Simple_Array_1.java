package Arrays;

import java.util.Scanner;

public class Simple_Array_1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int [] arr = new int[5];
        for(int i = 0; i<=4;i++){
            arr[i]=input.nextInt();
        }
        for(int j=0;j<=4;j++){
            System.out.print(arr[j]+" ");
        }

    }
}
