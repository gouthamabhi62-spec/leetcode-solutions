class Solution {
    public int arrayPairSum(int[] nums) {
        int s=0;
        int n=nums.length;
        Arrays.sort(nums);
        for(int i=0;i<n-1;i+=2){
            s+=nums[i];
        }
        return s;
    }
}