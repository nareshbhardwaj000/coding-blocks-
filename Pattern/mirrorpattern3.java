package Pattern;
import java.util.Scanner;

public class mirrorpattern3 {
        public static void main(String[] args) {
        System.out.println("take a input");
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        int row=1;
        int star=n;
        int space=n-1;
     
        while(row<=2*n-1){
            int i=1;
            while(i<= space){
                System.out.print("  ");
                i++;
            }
            int j=1;
            while(j<=star){
                System.out.print("* ");
                j++;
            }
           if(row<n){
            star--;
            space--;
           }
           else{
            star++;
            space++;
           }
           row++;
            System.out.println();

        }
    }
}

// take a input
// 5
//         * * * * * 
//       * * * * 
//     * * * 
//   * * 
// * 
//   * * 
//     * * * 
//       * * * * 
//         * * * * * 