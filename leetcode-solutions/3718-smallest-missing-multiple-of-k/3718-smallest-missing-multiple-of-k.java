class Solution {
    public int missingMultiple(int[] nums, int k) {
        HashSet<Integer> hs=new HashSet<>();
        for(int i:nums){
            hs.add(i);
        }
        for(int j=k;j<Integer.MAX_VALUE;j+=k){
            if(!hs.contains(j)){
                return j;
            }
        }
        return -1;
    }
}