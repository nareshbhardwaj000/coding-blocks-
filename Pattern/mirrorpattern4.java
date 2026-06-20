
import java.util.Scanner;

public class mirrorpattern4 {
    public static void main( String args[]){
        System.out.println("take a input");
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        int row=1;
        int star=n/2;
        int space=1;
     
        while(row<=n){
            int i=1;
            while(i<= star){
                System.out.print("* ");
                i++;
            }
            int j=1;
            while(j<=space){
                System.out.print("  ");
                j++;
            }
            int k=1;
            // if( row==1 || row==n){
            //     k=2;
            // }
            while( k<=star){
                System.out.print("* ");
                k++;
            }
           if(row<=(n/2)){
            star--;
            space= space+2;
           }
           else{
            star++;
            space= space-2;
           }
           row++;
            System.out.println();

        }
    }
}
// take a input
// 7
// * * *   * * * 
// * *       * * 
// *           * 
              
// *           * 
// * *       * * 
// * * *   * * * 