class Solution {
    public boolean wordBreak(String s, List<String> words) {
        int n=s.length();
        int[] dp= new int[n+1];
        dp[n]=1;

        for(int i=n-1; i>=0; i--){
            for(String word: words){
                int t = word.length();
                if(i+t <= n && s.substring(i, i+word.length()).equals(word)){
                    dp[i]=dp[i+word.length()];
                }
                if(dp[i]==1)
                    break;
            }
        }
        for(int d: dp){
            System.out.print(" "+d);
        }
        return dp[0]==1 ? true : false;
    }
}
