class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        return Math.max(nums[0],
            Math.max(dp(nums, 0, n-1), dp(nums, 1, n)));
    }

    private int dp(int[] nums, int l, int r){
        int res1=0, res2=0, res=0;
        for(int i=l; i<r; i++){
            res = Math.max(res1+nums[i], res2);
            res1=res2;
            res2=res;
        }
        return res;
    }
}
