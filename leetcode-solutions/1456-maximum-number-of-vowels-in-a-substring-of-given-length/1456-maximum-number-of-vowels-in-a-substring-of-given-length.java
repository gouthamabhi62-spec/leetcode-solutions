class Solution {
    public boolean isVowel(char ch){
            return ch=='a'|| ch=='e'|| ch=='i'|| ch=='o'|| ch=='u';
        }
    public int maxVowels(String s, int k) {
        int count=0;
        for(int i=0;i<k;i++){
            if(isVowel(s.charAt(i))){
                count++;
            }}
            int max=count;
            for(int j=k;j<s.length();j++){
                if(isVowel(s.charAt(j-k))){
                count--;
            }
            if(isVowel(s.charAt(j))){
                count++;
            }
            max=Math.max(max,count);
            }
        
        return max;
    }
}