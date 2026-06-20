package lec_4;

public class binarytodecimal {
    public static void main(String args[]){
        int n=111;
        int sum=0;
        int mul=1;
        while(n>0){
            int rem=n%10;// jis base m jana hota h usse reminder nikalte h 
            sum=sum+rem*mul;
            n=n/10;// jis base m jana hota h usse nikalte h
            mul=mul*2;// jis base ka nikalte h wo h ye 
        }
        System.out.println(sum);
    }
}
// ye jo likha hua h wo h jab kisi jisme jana ho ya jisse jana ho unme se ek decimal ho 