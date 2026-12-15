class Solution {
    public int[] diStringMatch(String s) {
        int n=s.length();
        int [] arr=new int[n+1];
        int l=0;
        int h=n;
        for(int i=0;i<n;i++){
            if(s.charAt(i)=='I'){
               arr[i]= l++;
            }
            else{
               arr[i]= h--;
            }
        }
        arr[n]=l;
        return arr;
    }
}