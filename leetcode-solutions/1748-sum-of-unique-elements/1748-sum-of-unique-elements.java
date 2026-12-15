class Solution {
    public int sumOfUnique(int[] nums) {
        int s=0;
        for(int i:nums){
            int c=0;
            for(int j:nums){
                if(i==j){
                    c++;

                }
            }
            if(c==1){
                s+=i;
            }

       
        }
       return s; 
    }
  
}