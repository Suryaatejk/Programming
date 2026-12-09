class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n=nums.length;
        int ans[]=new int[n];
        int pro=1;
        int zero=0;
        for(int ele:nums) {
            if(ele!=0) {
                pro*=ele;
            }
            else {
                zero++;
            }
        }
        if(zero>1) {
            return ans;
        }
        for(int i=0;i<n;i++) {
            if(zero==1) {
                if(nums[i]==0) {
                    ans[i]=pro;
                }
            }
            else {
                ans[i]=pro/nums[i];
            }
        }
        return ans;
    }
}  
