class Solution {
    public long countFairPairs(int[] nums, int lower, int upper) {
        int n=nums.length;
        long count=0;
        Arrays.sort(nums);
        for(int i=0;i<n;i++){
            int low=lower-nums[i];
            int high=upper-nums[i];
            int left=lowerBound(nums,i+1,n-1,low);
            int rigth=upperBound(nums,i+1,n-1,high);
            if(left<=rigth){
                count+=(rigth-left+1);
            }
        }
        return count;
    }
    public int lowerBound(int [] nums,int left,int rigth,int target){
        int ans=rigth+1;
        while(left<=rigth){
            int mid=left+(rigth-left)/2;
            if(nums[mid]>=target){
                ans=mid;
                rigth=mid-1;
            }else{
                left=mid+1;
            }
        }
        return ans;
    }
    public int upperBound(int [] nums,int left,int rigth,int target){
        int ans=left-1;
        while(left<=rigth){
            int mid=left+(rigth-left)/2;
            if(nums[mid]<=target){
                ans=mid;
                left=mid+1;
            }else{
                rigth=mid-1;
            }
        }
        return ans;
    }
}