class Solution {
    public int vowelStrings(String[] words, int left, int right) {
        int count=0;
        for(int i=left;i<=right;i++){
            String s=words[i];
            int n=s.length();
            if(isvowel(s.charAt(0)) && isvowel(s.charAt(n-1))){
                count++;
            }
        }
         return count;
    }
    public boolean isvowel(char ch){
            return ch=='a'|| ch=='e'||ch=='i'|| ch=='o'|| ch=='u';
        }
}