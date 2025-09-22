package Arrays;

public class reverse_ArrayMethod_2 {
    public static void main(String[] args) {
        int arr[]={39,9,5,2,30};
      int start=0;
      int end = arr.length-1;
      while(start<end){
          int temp = arr[end];
          arr[end] = arr[start];
          arr[start] = temp;
          start++;
          end--;
      }
      for(int i=0;i<=arr.length-1;i++){
          System.out.println(arr[i]);
      }
    }
}
