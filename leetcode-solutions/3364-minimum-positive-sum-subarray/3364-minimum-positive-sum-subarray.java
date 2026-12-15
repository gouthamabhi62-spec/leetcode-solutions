class Solution {
    public int minimumSumSubarray(List<Integer> nums, int l, int r) {
        int minsum=Integer.MAX_VALUE;
        for(int i=0;i<nums.size();i++){
            int sum=0;
            for(int j=i;j<nums.size() && j<i+r;j++){
                sum+=nums.get(j);
                int len=j-i+1;
                if(len>=l && sum>0){
                    minsum=Math.min(minsum,sum);
                }            }
        }
        return minsum==Integer.MAX_VALUE?-1:minsum;
    }
}