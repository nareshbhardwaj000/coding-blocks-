import java.util.*;
public class numbermirrorpattern {  

        public static void main(String args[]){
        System.out.print( " take a input");
        Scanner sc= new Scanner(System.in);
        int n= sc.nextInt();
         int row=1;
         int space =n-1;
         int star=1;
       
         while(row<=n){
            int i=1;
            while( i<=space){
                System.out.print("  ");
                i++;
            }
            int j=1;
              int val=1;
            while(j<=star){
                System.out.print( val +" ");
                if(j<=star/2){
                    val++;
                }else{
                    val--;
                }
            
                j++;
            }
            row++;
            star=star+2;
            space--;
            System.out.println();
         }

    }
    
}
//        1 
//       1 2 1 
//     1 2 3 2 1 
//   1 2 3 4 3 2 1 
// 1 2 3 4 5 4 3 2 1 