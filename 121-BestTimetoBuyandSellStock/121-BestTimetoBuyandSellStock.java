// Last updated: 12/8/2026, 7:05:10 PM
1class Solution {
2    public int maxProfit(int[] prices) {
3        int buyPrice=Integer.MAX_VALUE;
4        int sellPrice=Integer.MIN_VALUE;
5        int profit=0;
6
7        for(int i=0;i<prices.length;i++){
8            if(prices[i]<buyPrice){
9                buyPrice = prices[i];
10                sellPrice = 0;
11            }
12            if(prices[i]>sellPrice){
13                sellPrice = prices[i];
14            }
15            profit = Math.max(profit,sellPrice-buyPrice);
16            
17        }
18
19        return profit;
20    }
21}