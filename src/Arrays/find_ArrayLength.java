package Arrays;

public class find_ArrayLength {
    public static void main(String[] args) {
//        int numbers [] = new int[5];
         int num []={4,9,8,6,5};
//        System.out.println(num.length); USing Method .length use find lenght od array otherwise use this,
        int sum = 0;
        for(int i=0;i<5;i++){
            System.out.println(num[i]);
            sum++;
        }
        System.out.println("Length of Array is: "+sum);
    }
}
