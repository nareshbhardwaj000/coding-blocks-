package Arrays;

public class linearSearch {
    public static void main(String[] args) {
        int arr[]= { 3,2,5,6,76,4,3};
        int item=6;
        System.out.println( search(arr, item));
        
    }
    public static int  search(int arr[], int item){
        for(int i=0 ;i<arr.length ;i++){
            if(arr[i]==item){
                return i;
            }

        }
        return -1;
    }



    
}
