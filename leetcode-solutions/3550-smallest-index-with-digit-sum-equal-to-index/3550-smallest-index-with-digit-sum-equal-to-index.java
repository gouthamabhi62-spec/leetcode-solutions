class Solution {
    public int smallestIndex(int[] nums) {
       int a;
       for(int i=0;i<nums.length;i++){
        a=nums[i];
        int s=0;
        if(a==0){
            s=0;
        }else{
            while(a!=0){
                s+=a%10;
            a=a/10;}
        }
        if(s==i){
            return i;
        }
       } return -1;
    }
}