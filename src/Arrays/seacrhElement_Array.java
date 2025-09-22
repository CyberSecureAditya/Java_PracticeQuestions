package Arrays;

public class seacrhElement_Array {
    public static void main(String[] args) {
        int arr[]={3,5,6,7,8,9,6};
        int findvalue =6;int count=0;
        for(int i =0;i<=arr.length-1;i++){
            if(findvalue==arr[i]){
                count++;
            }
        }
        if(count>0){
            System.out.println("Item is Found "+count+" times");
        }else
            System.out.println("Item Not Found");
    }
}
