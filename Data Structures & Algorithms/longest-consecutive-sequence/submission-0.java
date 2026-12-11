class Solution {
    public int longestConsecutive(int[] nums) {
        int n=nums.length;
        if(n==0) {
            return 0;
        }
        Set<Integer> set=new HashSet<>();
        for(int ele:nums) {
            set.add(ele);
        }
        int longest=0;
        for(int i=0;i<n;i++) {
            if(!set.contains(nums[i]-1)) {
                int curr=nums[i];
                int c=1;
                while(set.contains(curr+1)) {
                    curr++;
                    c++;
                }
                longest=Math.max(longest,c);
            }
        }
        return longest;
    }
}
