class Solution {
    public int maxProfit(int[] prices){
        int Maxprofit = 0;
        int buyprice = prices[0];
        for(int k = 0 ; k < prices.length ; k++){
            if(prices[k] > buyprice){
                Maxprofit = Math.max(Maxprofit , prices[k] - buyprice);
            }else{
                buyprice = prices[k];
            }
        }
        return Maxprofit;
    }
}