class Solution {
    public int minAddToMakeValid(String s) {
        int add=0;
        int moves=0;
        for(char ch:s.toCharArray()){
            if(ch=='('){
                add++;}
            else{
                if(add>0){
                    add--;
                }
                else{
                    moves++;
                }
            }
            
        }
        return add+moves;
    }
}