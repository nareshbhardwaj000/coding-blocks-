package Pattern;
import java.util.*;

public class pattern5 {
    public static void main(String[] args) {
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
            if(j%2!=0){
            System.out.print("* ");
            }else 
            {
                System.out.print("! ");
            }
            j++;
        }
        row++;
        space--;
        star=star+2;
        System.out.println();

    }


    }
}
