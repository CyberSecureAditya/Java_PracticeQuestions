package Loops;
/*
    * * * * *   //5
     *     *    //4
      *   *     //3
       * *      //2
        *       //1
*/
public class Pattern_8b {
    public static void main(String[] args) {
        for(int i=1; i<=5; i++){
            for(int j=1; j<=i; j++){
                System.out.print(" ");
            }
            for(int j=1; j<=6-i; j++){
                if (i==1 || j==1 || j==6-i) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}
