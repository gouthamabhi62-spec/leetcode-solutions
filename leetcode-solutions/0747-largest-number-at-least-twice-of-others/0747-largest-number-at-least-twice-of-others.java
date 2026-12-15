class Solution {
    public int dominantIndex(int[] nums) {
        int maxIndex=-1;
        int maxElement=Integer.MIN_VALUE;
        int n=nums.length;
        for(int i=0;i<n;i++){
            if(nums[i]>maxElement){
                maxIndex=i;
                maxElement=nums[i];
            }
        }
        for(int j=0;j<n;j++){
            if(j != maxIndex){
                if(2*nums[j]>maxElement){
                    return -1;
                }
            }
        }
       return maxIndex;
    }
}