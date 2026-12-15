class Solution {
    public int findNonMinOrMax(int[] nums) {
        int n=nums.length;
        Arrays.sort(nums);
        int i=1;
        while(n<3){
            return -1;
        }
        return nums[i];
    }
}