class Solution {
    public int climbStairs(int n) {
        if(n<=3)
            return n;

        int n1=1, n2=2, num=3;
        for(int i=3; i<=n; i++){
            num = n1+n2;
            n1=n2;
            n2=num;
        }
        return num;
    }
}
