package Arrays;

public class repetingElement_Array {
    public static void main(String[] args) {
        int[] arr={9,3,7,6,5,3};
        for(int i=0;i<=arr.length-1;i++){
            for(int j=i+1;j<=arr.length-1;j++){
                if(arr[i]==arr[j]){
                    System.out.println("Repeating Item is: "+arr[i]);
                }
            }
        }

    }
}
