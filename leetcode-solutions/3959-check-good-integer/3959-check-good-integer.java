class Solution {
    public boolean checkGoodInteger(int n) {
      long digitSum=0;
       long squareSum=0;
        String s=String.valueOf(n);
        long [] nums=new long[s.length()];
        for(int i=0;i<s.length();i++){
            nums[i]=s.charAt(i)-'0';
        }
        for(int j=0;j<nums.length;j++){
            digitSum+=nums[j];
            squareSum+=nums[j]*nums[j];
            if(squareSum - digitSum >= 50){
                return true;
            }
        }
        return false;
    }
}