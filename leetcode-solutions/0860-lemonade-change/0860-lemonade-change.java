class Solution {
    public boolean lemonadeChange(int[] bills) {
        int f=0;
        int t=0;
        
        for(int i=0;i<bills.length;i++){
            if(bills[i]==5){
                f++;
            }
            else if(bills[i]==10){
                if(f>=1){
                    f--;
                    t++;
                }
                else{
                    return false;

                }
            }
            else if(bills[i]==20){
                if(f>=1 && t>=1){
                    f--;
                    t--;
                    continue;
                }
                else if(f>=3){
                    f-=3;
                    continue;
                }
                return false;
            }
        
            
        }
        return true;
    }
}