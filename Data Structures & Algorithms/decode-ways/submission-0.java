class Solution {
    public int numDecodings(String s) {
        int n = s.length();
        int[] dp = new int[n+1];
        Arrays.fill(dp, -1);

        dp[n]=1;
        dp(0, n, dp, s);
        return dp[0];
    }

    private int dp(int i, int n, int[] dp, String str){
        if(i<0 || i>n)
            return 0;
        if(dp[i]!=-1)
            return dp[i];
        
        if(str.charAt(i)=='0') {
            dp[i] = 0;
            return 0;
        }
        int res = dp(i+1, n, dp, str);
        if(i+1 < n && (str.charAt(i)=='1' || str.charAt(i)=='2' && str.charAt(i+1)<'7')){
            res += dp(i+2, n, dp, str);
        }
        dp[i] = res;
        return dp[i];
    }
}
