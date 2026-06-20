package Pattern;

import java.util.Scanner;

public class pattern7 {
    public static void main(String args[]){
        System.out.println("take a input");
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        int row=1;
        int star=1;
        while(row<=2*n-1){
            int i=1;
            while(i<=star){
            System.out.print("* ");
            i++;
            }
// mirror
        if( row<n){
            star++;
        }
        else{
            star--;
        }
        row++;
        System.out.println();
        }
        
    }
}
