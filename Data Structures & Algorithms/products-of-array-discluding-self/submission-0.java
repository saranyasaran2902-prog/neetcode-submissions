class Solution {
    public int[] productExceptSelf(int[] nums) {
        int a=1;
        int t[]=new int[nums.length];
        for(int i=0;i<nums.length;i++){
            a=1;
          for(int j=0;j<nums.length;j++){
            if(i!=j){
              a*=nums[j];
            }
          }
           t[i] =a;
        }
       
        return t;
    }
}  
