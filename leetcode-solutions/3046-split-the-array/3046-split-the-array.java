class Solution {
    public boolean isPossibleToSplit(int[] nums) {
        Map<Integer,Integer> freqmap=new HashMap<>();
        for(int i:nums){
            freqmap.put(i,freqmap.getOrDefault(i,0)+1);
            if(freqmap.get(i)>2){
                return false;
            }
            
        }
        return true;
    }
}