class Solution {
    public int averageValue(int[] nums) {
      int avg=0;
      int c=0;
      int s=0;
      for(int i:nums){
        if(i%6==0){
            c++;
            s+=i;
            avg=s/c;
        }
      }  return avg;
    }
}