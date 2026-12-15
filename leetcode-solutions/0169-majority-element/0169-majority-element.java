class Solution {
    public int majorityElement(int[] nums) {
        return majorityElement(nums,0,nums.length-1);}
        public int majorityElement(int[] nums,int low,int high){
           if(low==high){
            return nums[low];

           }       
        
            int mid=low+(high-low)/2;
            int left=majorityElement(nums,low,mid);
            int rigth=majorityElement(nums,mid+1,high);
            if(left==rigth)
                return left;
            int lcount=count(nums,left,low,high);
            int rcount=count(nums,rigth,low,high);
            if(lcount>rcount)
                return left;
            else
                return rigth;
        }
 public int count(int[] nums, int target, int low, int high) {
    int count=0;
    for(int i=low;i<=high;i++){
        if(nums[i]==target){
            count++;
        }
    }
    return count;
 }

    }
