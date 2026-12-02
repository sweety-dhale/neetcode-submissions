class Solution {
    public int coinChange(int[] coins, int amount) {
        Arrays.sort(coins);

        int len = coins.length;
        int[] dp = new int[amount+1];
        Arrays.fill(dp, amount+1);
        dp[0]=0;
        for(int i=1; i<=amount; i++){
            int a = i;
            for(int c : coins){
                if(a - c >= 0){
                    dp[i] = Math.min(dp[i], 1 + dp[a-c]);
                }
            }
        }

        return dp[amount] == (amount+1) ? -1 : dp[amount];
    }
}
