package Pattern;
 import java.util.*;
public class pattern_4 {
    public static void main(String args[]){
    System.out.println("take a input");
      Scanner sc= new Scanner(System.in);
       
      int n= sc.nextInt();
    
        int row=1;
        int star=1;
        int space=n-1;
        while(row<=n){
        int i=1;
        while(i<=space){
            System.out.print("  ");
            i++;
        }
        int j=1;
        while(j<=star){
            System.out.print("* ");
            j++;
        }
        row++;
        space--;
        star=star+2;
        System.out.println();

    }
    }
    
}
