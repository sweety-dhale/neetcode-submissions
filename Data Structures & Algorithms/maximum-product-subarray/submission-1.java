class Solution {
    public int maxProduct(int[] nums) {
        int res = nums[0], minp = 1, maxp = 1;
        for(int num : nums) {
            int p = num*maxp;
            maxp = Math.max(num, Math.max(p, num*minp));
            minp = Math.min(num, Math.min(p, num*minp));
            res = Math.max(res, maxp);
        }
        return res;
    }
}
