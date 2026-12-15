class Solution {
    public int findMiddleIndex(int[] nums) {
        int totalsum=0;
        for(int num:nums){
            totalsum+=num;
        }
        int lsum=0;
        for(int i=0;i<nums.length;i++){
            int rsum=totalsum-lsum-nums[i];
            if(lsum==rsum)
                return i;
            else
                lsum+=nums[i];
        }
        return -1;
    }
}