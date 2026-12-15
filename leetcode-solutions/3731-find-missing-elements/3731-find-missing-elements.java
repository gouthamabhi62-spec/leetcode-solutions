class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        int min=Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE;
        Set<Integer> p=new HashSet();
        for(int num:nums){
            min=Math.min(min,num);
            max=Math.max(max,num);
            p.add(num);
        }
        List<Integer> m=new ArrayList<>();
        for(int i=min+1;i<max;i++){
            if(!p.contains(i)){
                m.add(i);
            }
        }
        return m;
    }
}