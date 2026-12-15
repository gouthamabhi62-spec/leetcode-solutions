class Solution {
    public int[] sortArrayByParityII(int[] nums) {
        int n=nums.length;
        int evenindex=0;
        int oddindex=1;
        int [] temp=new int[n];
        for(int i=0;i<n;i++){
            if(nums[i]%2==0){
                temp[evenindex]=nums[i];
                evenindex+=2;
            }
            else{
                temp[oddindex]=nums[i];
                oddindex+=2;
            }
        }
        return temp;
    }
}