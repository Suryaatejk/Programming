class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int n1=s1.length();
        int n2=s2.length();

        if(n1>n2) {
            return false;
        }

        Map<Character,Integer> map=new HashMap<>();
        Map<Character,Integer> map2=new HashMap<>();
        for(int i=0;i<n1;i++) {
            char ch=s1.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
            char chh=s2.charAt(i);
            map2.put(chh,map2.getOrDefault(chh,0)+1);
        }
        if(map.equals(map2)) {
            return true;
        }
        for(int i=n1;i<n2;i++) {
            char ch=s2.charAt(i);
            map2.put(ch,map2.getOrDefault(ch,0)+1);
            char rr=s2.charAt(i-n1);
            map2.put(rr,map2.get(rr)-1);
            if(map2.get(rr)<=0) {
                map2.remove(rr);
            } 
            if(map.equals(map2)) {
                return true;
            }
        }
        if(map.equals(map2)) {
            return true;
        }
        return false;
    }
}
