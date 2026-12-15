class Solution {
    public int maxLength(int[] nums) {
         int max=1;
        for(int i=0;i<nums.length;i++){
            long prod=1;
            long lcm=1;
            long gcd=0;

            for( int j=i;j<nums.length;j++){
                prod*=nums[j];
                gcd=gcd(gcd,nums[j]);
                lcm=lcm(lcm,nums[j]);
                if(prod==gcd*lcm){
                    max=Math.max(max,j-i+1);
                }
            }
        }
        return max;
    }
    public long gcd(long a,long b){
            while(b!=0){
                long temp=a%b;
                a=b;
                b=temp;
            }
            return a;
        }
        public long lcm(long a, long b){
            return (a/gcd(a,b))*b;
        }
}