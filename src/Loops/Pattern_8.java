package Loops;
/**
     * //1
    * * //3
   *   * //5
  ******* //7
 */
public class Pattern_8 {
    public static void main(String[] args) {
        for(int i=1;i<=4;i++){
            for(int s=1;s<=4-i;s++){
                System.out.print(" ");
            }
            for(int j=1;j<=2*i-1;j++){
                if(i==4||j==1||j==5||j==3 && i==2){
                    System.out.print("*");
                }else
                    System.out.print(" ");
            }
            System.out.println();
        }
    }
}
