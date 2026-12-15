class Solution {
    public int maxProfit(int[] prices) {
        int minprice=prices[0];
        int maxprice=0;
        for(int i=0;i<prices.length;i++){
            if(minprice>prices[i]){
                minprice=prices[i];
            }
            int profit=prices[i]-minprice;
            if(maxprice<profit){
                maxprice=profit;
            }
        }
        return maxprice;
    }
}