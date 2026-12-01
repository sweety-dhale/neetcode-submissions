class Solution {
    public int climbStairs(int n) {
        if(n<=3)
            return n;

        int[] combo = new int[n+1];
        combo[0]=0;
        combo[1]=1;
        combo[2]=2;
        combo[3]=3;
        for(int i=4; i<=n; i++){
            combo[i]= combo[i-1]+combo[i-2];
        }
        return combo[n];
    }
}
