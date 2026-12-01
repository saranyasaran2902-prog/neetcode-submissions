class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n=nums.length;
        int pr[]=new int[n];
        int po[]=new int[n];
        int r[]=new int[n];
        pr[0]=1;
        for(int i=1;i<n;i++){
            pr[i]=pr[i-1]*nums[i-1];
        }
        po[n-1]=1;
        for(int i=n-2;i>=0;i--){
            po[i]=po[i+1]*nums[i+1];
        }
        for(int i=0;i<n;i++){
            r[i]=po[i]*pr[i];
        }
        return r;
    }
}  
