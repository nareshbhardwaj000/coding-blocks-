package lec_4;

public class decimaltobinary {
    public static void main(String args[]){
        int n=23;
        int sum=0;
        int multiple=1;
      
        while(n>0){
            int rem=n%2;
            sum=sum+rem*multiple;
            n=n/2;
            multiple=multiple*10;
        }
        System.out.println(sum);

    }
}
// nummber k liye jydatr while loop use krte h 
