class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length;
        int max=0;
        int minb=prices[0];
        for(int i=0;i<n;i++) {
            max=Math.max(max,prices[i]-minb);
            minb=Math.min(minb,prices[i]);
        }
        return max;
    }
}
