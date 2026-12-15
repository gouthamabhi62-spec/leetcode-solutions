class Solution {
    public int firstMissingPositive(int[] nums) {
        Arrays.sort(nums);
        int min=1;
        for(int num:nums){
            if(num<=0 || num<min){
                continue;
            }
            if(num==min){
                min++;
            }
            else if(num>min){
                return min;
            }
        }
        return min;

    }
    
}