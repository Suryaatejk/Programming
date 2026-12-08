class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> map=new HashMap<>();
        for(int i:nums) {
            map.put(i,map.getOrDefault(i,0)+1);
        }

        PriorityQueue<Integer> pq=new PriorityQueue<>((a,b)-> Integer.compare(map.get(a),map.get(b)));

        for(int ele:map.keySet()) {
            pq.offer(ele);
            if(pq.size()>k) {
                pq.poll();
            }
        }

        int ans[]=new int[k];
        for(int i=k-1;i>=0;i--) {
            ans[i]=pq.poll();
        }
        return ans;
    }
}
