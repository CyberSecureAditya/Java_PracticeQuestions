package Arrays;

public class copy_Array {
    public static void main(String[] args) {
        int arr1[] = {3,4,5,8,9};
        int arr2[] = new int[5];
        for(int i=0;i<=arr1.length-1;i++){
            arr2[i] = arr1[i];
        }
        for(int i=0;i<=arr2.length-1;i++){
            System.out.println(arr2[i]);
        }
    }
}
