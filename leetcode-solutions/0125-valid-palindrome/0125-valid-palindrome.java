class Solution {
    public boolean isPalindrome(String s) {
        StringBuilder str=new StringBuilder();
        for(char c:s.toCharArray()){
            if(Character.isLetterOrDigit(c)){
                str.append(Character.toLowerCase(c));
            }
        }
        String actual=str.toString();
        String rev=str.reverse().toString();
        
        return actual.equals(rev);
    }
    
    }
