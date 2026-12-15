class Solution {
    public int trap(int[] num) {

        int n=num.length;
        if(n==0) {
            return 0;
        }
        int ans=0;
        int pm[]=new int[n];
        int sm[]=new int[n];
        pm[0]=num[0];
        sm[n-1]=num[n-1];
        for(int i=1;i<n;i++) {
            pm[i]=Math.max(pm[i-1],num[i]);
        }
        for(int i=n-2;i>=0;i--) {
            sm[i]=Math.max(sm[i+1],num[i]);
        }

        for(int i=0;i<n;i++) {
            ans+=Math.min(pm[i],sm[i])-num[i];
        }
        return ans;

    }
}
