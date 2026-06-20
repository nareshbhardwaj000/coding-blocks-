package Arrays;

public class maxelement {
    public static void main(String[] args) {
        int arr[]={4,5,66,73,43,2,3,5 };
        System.out.println(max(arr));

    }
    public static int max(int arr[]){
        int m=arr[0];// Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>m){
            m=arr[i];
            }
        }
        return m;
    }
}
