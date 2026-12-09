class Solution {
    public int missingNumber(int[] nums) {
        int res = 0, n = nums.length;
        for(int i=0; i<n; i++){
            res ^= (i+1);
            res ^= nums[i];
        }
        return res;
    }
}
