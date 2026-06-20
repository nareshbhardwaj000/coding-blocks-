package Arrays;

public class rotate_array {
    public static void main(String[] args) {
        int []arr ={1,24,5,6,3,21,5};
        // rotatedarray(arr, 5);
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
    }
    //  public static void rotatedarray(int arr[], int k){
    //     int n=arr.length;
    //     k=k%n;
    //     for(int i=0;i<k;i++){
    //         int item=arr[n-1];
    //         for(int j=n-2; j>=0;j--){
    //             arr[j+1]=arr[j];

    //         }
    //         arr[0]=item;
    //     }
    // }
    public static void rotatedarray(int[] arr ,int k){
        int n=arr.length;
        k=k%n;
        reverse(arr, 0, n-1);
         reverse(arr, 0, k-1);
          reverse(arr,k, n-1);
    }


    public static void reverse(int arr[], int i, int j){
        while(i<j){
            int temp= arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;
        }

    }
}
