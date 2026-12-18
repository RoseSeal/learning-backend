class Solution {
    private static final int MOD = 1_000_000_007;
    public int countPartitions(int[] nums, int k) {
        int n = nums.length;
        Deque<Integer> minQ = new ArrayDeque<>(), maxQ = new ArrayDeque<>();
        long[] dp = new long[n + 1];
        long[] pre = new long[n + 2];
        dp[0] = 1;
        pre[1] = 1;
        int left = 0;
        for (int r = 0; r < n; r++) {
            while (!maxQ.isEmpty() && nums[maxQ.peekLast()] <= nums[r]) maxQ.pollLast();
            maxQ.addLast(r);
            while (!minQ.isEmpty() && nums[minQ.peekLast()] >= nums[r]) minQ.pollLast();
            minQ.addLast(r);
            while ((long) nums[maxQ.peekFirst()] - nums[minQ.peekFirst()] > k) {
                left++;
                if (maxQ.peekFirst() < left) maxQ.pollFirst();
                if (minQ.peekFirst() < left) minQ.pollFirst();
            }
            dp[r + 1] = ((pre[r + 1] - pre[left]) % MOD + MOD) % MOD; 
            pre[r + 2] = (pre[r + 1] + dp[r + 1]) % MOD;
        }

        return (int) dp[n];
    }
}