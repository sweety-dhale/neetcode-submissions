class Solution {
    public int maxProduct(int[] nums) {
        int n = nums.length;
        int res = nums[0], pref = 1, suff = 1;

        for(int i=0; i<n; i++){
            pref = nums[i]*(pref==0 ? 1 : pref);
            suff = nums[n-i-1]*(suff==0 ? 1 : suff);

            res = Math.max(res, Math.max(pref, suff));
        }
        return res;
    }
}
