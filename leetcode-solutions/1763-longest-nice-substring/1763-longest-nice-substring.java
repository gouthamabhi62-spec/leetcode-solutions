class Solution {
    public String longestNiceSubstring(String s) {
        if(s.length()<2){
            return "";
        }
        
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(!s.contains(String.valueOf(Character.toLowerCase(c)))|| !s.contains(String.valueOf(Character.toUpperCase(c)))){
                String l=longestNiceSubstring(s.substring(0,i));
                String r=longestNiceSubstring(s.substring(i+1));
                if(l.length()>=r.length()){
                    return l;
                }
                else{
                    return r;
                }

            }

        }
        return s;
    }
}