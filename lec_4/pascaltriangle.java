package lec_4;

public class pascaltriangle {
    public static void main (String args[]){
        int n=6;
        int row=0;
        int star=1;
        while( row<n){
            int i=0;
            int val=1;
            while(i<star){
                System.out.print(val+ " ");
                val=(( row-i)*val)/(i+1);
                i++;
            }
            row++;
            star++;
            System.out.println();
        }
    }
}
// row=n, r=i
// val =ncr0
// 1 
// 1 1 
// 1 2 1 
// 1 3 3 1 
// 1 4 6 4 1 
// 1 5 10 10 5 1 
