class Solution {
    public int maxProfit(int[] prices) {
        int buy = prices[0];
        int profit = 0;

        for(int p: prices){
            int diff = p - buy;
            profit = Math.max(profit, diff);
            buy = Math.min(buy, p);
        }
        return profit;
    }
}