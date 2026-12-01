class Solution {
    private int[] dp;
    public int rob(int[] nums) {
        int len = nums.length;
        // if(len<2){
        //     return nums[0];
        // }
        dp = new int[len];
        Arrays.fill(dp, -1);
        // dp[0]=nums[0];
        // dp[1]=nums[1];

        int res = 0;
        for(int i=0; i<len; i++){
            res = Math.max(res, dp(i, nums, len));
        }
        return res;
    }

    private int dp(int i, int[] cost, int n){
        if(i<0 || i>=n)
            return 0;
        if(dp[i]!=-1)
            return dp[i];
        dp[i] = cost[i] + Math.max(dp(i-2, cost, n), dp(i-3, cost, n));
        return dp[i];
    }
}
