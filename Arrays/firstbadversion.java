public class firstbadversion {
    public static void main(String[] args) {
        int 
    }
    public static int firstbadversion(int n){
        int lo=0;int hi=n;
        int ans=0;
        int mid= lo+ (hi-lo)/2;
        while( lo<=hi){
            if(isBadVersion(mid)== true){
                ans=mid;
                hi=mid-1;
            }
            else{
                lo=mid+1;
            }
        }
        return ans;
    }
    public static boolean isBadVersion(int mid){
        return false;
    }
}
