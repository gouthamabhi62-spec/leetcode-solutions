class Solution {
    public List<Integer> selfDividingNumbers(int left, int right) {
        List<Integer> r=new ArrayList<>();
        for(int i=left;i<=right;i++){
            int n=i;
            boolean flag=true;
            while(n>0){
                if(n%10==0||i%(n%10)!=0){
                    flag=false;
                    break;
                }
                n=n/10;
            }
            if(flag){
            r.add(i);
        }
        }
        
        return r;
    }
}