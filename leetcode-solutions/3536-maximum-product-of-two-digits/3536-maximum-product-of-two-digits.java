class Solution {
    public int maxProduct(int n) {
        String s=String.valueOf(n);
        int[] arr=new int[s.length()];
        for(int i=0;i<s.length();i++){
            arr[i]=s.charAt(i)-'0';
        }
        Arrays.sort(arr);
        int l=arr.length;
        int p2=arr[l-1]*arr[l-2];
        return p2;
    }
}