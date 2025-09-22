package Loops;
/*
    * * * * *
     *     *
      *   *
       * *
        *
       * *
      *   *
     *     *
    * * * * *
*/
public class Pattern_9 {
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
        for(int k=1; k<=4; k++){
            for(int l=5; l>=k+1; l--){
                System.out.print(" ");
            }
            for(int m=1; m<=k+1; m++){
                if (k==4 || m==1 ||m == k+1) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}
