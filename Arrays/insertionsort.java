public class insertionsort {
    public static void main(String[] args) {
        int arr[]= {2,4,2,4,6,-2,4};
        sort(arr);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
    }
    public static void sort(int arr[]){
        for (int i = 0; i < arr.length; i++) {
            insertelement(arr, i);
        }
    }
    public static void insertelement(int arr[], int i){
        int item=arr[i];
        int j=i-1;
        while(j>=0 && arr[j]>item){
            arr[j+1]=arr[j];
            j--;
        }
        arr[j+1]=item;
    }
}
 