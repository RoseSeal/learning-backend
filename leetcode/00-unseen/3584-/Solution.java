class Solution {
    public long maximumProduct(int[] nums, int m) {
        long ans = Long.MIN_VALUE;
        int max = nums[0];
        int min = max;
        int n = nums.length;
        for (int j = m - 1; j < n; j++) {
            int num = nums[j];
            int left = nums[j - m + 1];
            max = Math.max(max, left);
            min = Math.min(min, left);
            ans = Math.max(ans, 
                Math.max(1L * num * max, 1L * num * min)
            );
        }

        return ans;
    }
}