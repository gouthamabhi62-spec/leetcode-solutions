class Solution {
    public boolean isGood(int[] nums) {
        int n=nums.length;
        
        int max=n-1;
        Arrays.sort(nums);
        for(int i=0;i<n-1;i++){
        if(nums[i]!=i+1){
            return false;
        }}
        if(nums[n-1]!=max){
            return false;
    }
    return true;}
}