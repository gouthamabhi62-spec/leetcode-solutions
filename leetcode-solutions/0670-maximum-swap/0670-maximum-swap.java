class Solution {
    public int maximumSwap(int num) {
        int max=num;
        char [] digits=String.valueOf(num).toCharArray();
     int n=  digits.length;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                swap(digits,i,j);
                int val=Integer.parseInt(new String(digits));
                max=Math.max(max,val);
                swap(digits,i,j);

            }
        }
        return max;
    }
    public void swap(char [] digits,int i,int j ){
        char temp=digits[i];
        digits[i]=digits[j];
        digits[j]=temp;
    }
}