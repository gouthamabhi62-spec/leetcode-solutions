class Solution {
    public int minSubArrayLen(int target, int[] nums) {
       int left=0;
       int sum=0;
       int len=Integer.MAX_VALUE;
       for(int rigth=0;rigth<nums.length;rigth++){
        sum+=nums[rigth];
        while(sum>=target){
            len=Math.min(len,rigth-left+1);
            sum-=nums[left];
            left++;
        }
       }
       return len==Integer.MAX_VALUE?0:len;
    }
}