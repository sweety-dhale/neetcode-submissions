class Solution {
    public String longestPalindrome(String s) {
        int n = s.length();
        String str = "", res = "";
        for(int i=0; i<n; i++){
            str = getPalindrome(i, i, n, s);
            if(str.length()>res.length()){
                res = str;
            }
            str = getPalindrome(i, i+1, n, s);
            if(str.length()>res.length()){
                res = str;
            }
        }
        return res;
    }

    private String getPalindrome(int l, int r, int n, String str){
        int strLen = 0;
        String res = "";
        while(l>=0 && r<n && str.charAt(l)==str.charAt(r)){
            if(r-l+1 > strLen){
                strLen = (r-l+1);
                res = str.substring(l, r+1);
            }
            l--;
            r++;
        }
        return res;
    }
}
