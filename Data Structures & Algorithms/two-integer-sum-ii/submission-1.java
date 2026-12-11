class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int a[]=new int[2];
        int n=numbers.length;
        Set<Integer> set=new HashSet<>();
        Map<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<n;i++) {
            int ele=target-numbers[i];
            if(map.containsKey(ele)) {
                return new int[] {map.get(ele),i+1};
            }
            map.put(numbers[i],i+1);
        }
        return a;
    }
}
