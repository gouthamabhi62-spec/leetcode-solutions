class Solution {
    public List<Integer> majorityElement(int[] nums) {
        ArrayList<Integer> a=new ArrayList<>();
        HashMap<Integer,Integer> m=new HashMap<>();
        int n=nums.length;
        for(Integer p:nums){
            m.put(p,m.getOrDefault(p,0)+1);
        }
        for(int key:m.keySet()){
            if(m.get(key)>(n/3)){
               a.add(key); 
            }
        }
        
        
     return a;           
    }
}