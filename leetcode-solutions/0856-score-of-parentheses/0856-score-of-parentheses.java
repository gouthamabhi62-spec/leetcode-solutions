class Solution {
    public int scoreOfParentheses(String s) {
     if(s.equals("()")){
        return 1;
     } 
     int score=0;
     int bal=0;
     int start=0;
     for(int i=0;i<s.length();i++){
        if(s.charAt(i)=='('){
            bal++;}
        else{
            bal--;
        }
        if(bal==0){
            if(start==0 && i==s.length()-1){
                return 2*scoreOfParentheses(s.substring(1, s.length() - 1));
            }
            score += scoreOfParentheses(s.substring(start, i + 1));
                start = i + 1;
        }
        }
        return score;
     }
     
    }
