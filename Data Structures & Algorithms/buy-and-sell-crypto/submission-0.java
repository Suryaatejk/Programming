class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length;
        int ans=0;
        for(int i=0;i<n;i++) {
            int ele=prices[i];
            int max=0;
            for(int j=i+1;j<n;j++) {
                max=Math.max(max,prices[j]);
            }
            ans=Math.max(ans,max-ele);
        }
        return ans;
    }
}
