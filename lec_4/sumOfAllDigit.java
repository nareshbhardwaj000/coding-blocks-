package lec_4;

public class sumOfAllDigit {
    public static void main(String args[]){
        int n=3849;
        int sum=0;
        while(n>0){
            int rem=n%10;
         sum=rem+sum;
          n=n/10;
        }
        System.out.println( sum+" ");
    }
    
}
