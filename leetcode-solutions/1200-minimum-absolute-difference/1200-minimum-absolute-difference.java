class Solution {
    public List<List<Integer>> minimumAbsDifference(int[] nums) {
        List<List<Integer>> l=new ArrayList<>();
        Arrays.sort(nums);
        int n=nums.length;
        int min=Integer.MAX_VALUE;
        for(int i=0;i<n-1;i++){
            if(nums[i+1]-nums[i]<min){
                min=nums[i+1]-nums[i];
            }
        }
        
        for(int i=0;i<n-1;i++){
            if(nums[i+1]-nums[i]==min){
                List<Integer> al=new ArrayList<>();
                al.add(nums[i]);
                al.add(nums[i+1]);
                l.add(al);
            }

        }
        return l;
    }
}