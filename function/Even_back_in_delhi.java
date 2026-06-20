package function;
import java.util.*;
public class Even_back_in_delhi {
    public static void main(String[] args) {
     Scanner sc= new Scanner(System.in);
     int t=sc.nextInt();
     while(t-->0){
        int n= sc.nextInt();
       if(carno(n)==true){
        System.out.println("yes");
       }
       else{
        System.out.println("no");
       }
    } 
}
    public static boolean carno(int n){
        int sumeven=0;
        int sumodd=0;
        while(n>0){
            int rem=n%10;
            if(rem%2==0){
                sumeven+=rem;
            }
            else{
                sumodd+=rem;
            }
        }
        if(sumeven%4==0 || sumodd%3 == 0){
            return true;
        }
        else {
            return false ;
        }
    }
}
