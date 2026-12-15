class Solution {
    public int mostFrequentEven(int[] nums) {
        Arrays.sort(nums);
        LinkedHashMap<Integer,Integer> m=new LinkedHashMap<>();
        int n=nums.length;
        for(int i=0;i<n;i++){
            if(nums[i]%2==0){
            m.put(nums[i],m.getOrDefault(nums[i],0)+1);
            }
        }
        int max=Integer.MIN_VALUE;
        int ans=-1;
        for(int key:m.keySet()){
            if(m.get(key)>max){
                max=m.get(key);
                ans=key; 
          
            }
            
            
        }
        return ans;
    }
}