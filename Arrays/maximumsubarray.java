public class maximumsubarray {
    public static void main(String[] args) {
        int arr[]={3,4,2,-1,-3,-5};
        System.out.println(subarray(arr));
        
      
    }
    public static int  subarray(int arr[]){
         int ans =Integer.MIN_VALUE;
         int sum=0;
        for (int i = 0; i < arr.length; i++) {
            sum=sum+arr[i];
            ans=Math.max(ans,sum);
            if(sum<0){
                sum=0;
            }
        }
        return ans;
    }
}
