class Solution {

    public String encode(List<String> strs) {
        if(strs.size()==0) {
            return "";
        }
        StringBuilder sb=new StringBuilder();
        List<Integer> list=new ArrayList<>();
        for(String s:strs) {
            list.add(s.length());
        }
        for(int ele:list) {
            sb.append(ele);
            sb.append(",");
        }
        sb.append("#");
        for(String s:strs) {
            sb.append(s);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        if(str.length()==0) {
            return new ArrayList<>();
        }
        List<String> list=new ArrayList<>();
        List<Integer> siz=new ArrayList<>();
        int i=0;
        while(str.charAt(i)!='#') {
            StringBuilder cur=new StringBuilder();
            while(str.charAt(i)!=',') {
                cur.append(str.charAt(i));
                i++;
            }
            siz.add(Integer.parseInt(cur.toString()));
            i++;
        }
        i++;
        for(int ele:siz) {
            list.add(str.substring(i,i+ele));
            i+=ele;
        }
        return list;
    }
}
