class Solution {
    public int uniquePaths(int m, int n) {
        int[] dp = new int[m+1];
        dp[m-1]=1;

        for(int j=n-1; j>=0; j--){
            for(int i=m-1; i>=0; i--){
                dp[i] += dp[i+1];
            }
        }
        return dp[0];
    }
}
