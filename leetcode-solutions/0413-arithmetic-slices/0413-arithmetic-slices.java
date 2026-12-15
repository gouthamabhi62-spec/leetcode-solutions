class Solution {
    public int numberOfArithmeticSlices(int[] nums) {
        int curr=0;
        int count=0;
        for(int i=2;i<nums.length;i++){
            int d1=nums[i]-nums[i-1];
            int d2=nums[i-1]-nums[i-2];
            if(d1==d2){
                curr++;
                count+=curr;
            }
            else{
                curr=0;
            }
        }
        return count;
    }
}