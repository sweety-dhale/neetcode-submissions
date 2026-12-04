class Solution {
    public int jump(int[] nums) {
        int n = nums.length, count = 0;

        int l = 0, r = 0;
        int i = 0, farthest = 0;

        while(i<=r && i<n-1){
            farthest = Math.max(farthest, i+nums[i]);
            if(i==r){
                // l=r+1;
                r=farthest;
                count++;
            }
            i++;
        }
        
        return count;
    }
}
