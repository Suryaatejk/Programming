class Solution {
    public int characterReplacement(String s, int k) {
        int ans=0;
        int n=s.length();
        Set<Character> set=new HashSet<>();
        for(char ch:s.toCharArray()) {
            set.add(ch);
        }

        for(char ch:set) {
            int c=0;
            int i=0;
            for(int j=0;j<n;j++) {
                if(s.charAt(j)==ch) {
                    c++;
                }
                while((j-i+1)-c>k) {
                    if(s.charAt(i)==ch) {
                        c--;
                    }
                    i++;
                }
                ans=Math.max(ans,j-i+1);
            }
        }
        return ans;
    }
}
