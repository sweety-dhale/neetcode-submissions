class Solution {
    public int[] countBits(int n) {
        int[] res = new int[n+1];
        for(int i=0; i<=n; i++){
            res[i] = getOnes(i);
        }
        return res;
    }

    private int getOnes(int n){
        int res = 0;
        while(n>0){
            n &= (n-1);
            res++;
        }
        return res;
    }
}
