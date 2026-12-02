class Solution {
    public int countSubstrings(String s) {
        int n = s.length(), res = 0;

        for(int i=0; i<n; i++){
            res += getPalindromeCount(i, i, n, s);
            res += getPalindromeCount(i, i+1, n, s);
        }
        return res;
    }

    private int getPalindromeCount(int l, int r, int n, String str){
        int count = 0;
        while(l>=0 && r<n && str.charAt(l)==str.charAt(r)){
            count++;
            l--;
            r++;
        }
        return count;
    }
}
