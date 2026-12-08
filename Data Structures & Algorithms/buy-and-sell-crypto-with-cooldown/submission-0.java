class Solution {
    private Map<String, Integer> dp = new HashMap<>();
    
    public int maxProfit(int[] prices) {
        int maxProfit = dfs(0, true, prices);
        return maxProfit;
    }

    private int dfs(int i, boolean buying, int[] prices){
        if(i>=prices.length){
            return 0;
        }

        String key = i+"-"+buying;
        if(dp.containsKey(key)){
            return dp.get(key);
        }

        int cd = dfs(i+1, buying, prices), maxP = 0;
        if(buying){
            int buy = dfs(i+1, false, prices) - prices[i];
            maxP = Math.max(buy, cd);
        } else {
            int sell = dfs(i+2, true, prices) + prices[i];
            maxP = Math.max(sell, cd);
        }
        dp.put(key, maxP);
        return dp.get(key);
    }
}
