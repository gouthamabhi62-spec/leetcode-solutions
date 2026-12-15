class Solution {
    public int[] rowAndMaximumOnes(int[][] mat) {
        int max=0;
        int in=0;
        for(int i=0;i<mat.length;i++){
            int c=0;
            for(int j=0;j<mat[i].length;j++){
                
                if(mat[i][j]==1){
                    c++;
                    if(c>max){
                    max=c;
                    in=i;
                    }
                }
            }
            
        }
        return new int[]{in,max};
    }
}