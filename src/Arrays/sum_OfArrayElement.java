package Arrays;

public class sum_OfArrayElement {
    public static void main(String[] args) {
        int num[] = {1,2,3,4,5};
        int sum =0;
        for(int i=0;i<=num.length-1;i++){
            sum= sum+num[i];
        }
        System.out.println("Sum of Array Element is: "+sum);
    }
}
