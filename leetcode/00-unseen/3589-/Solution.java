class Solution {
    public int primeSubarray(int[] nums, int k) {
        boolean[] isPrime = sieve();
        Deque<Integer> maxQ = new ArrayDeque<>();
        Deque<Integer> minQ = new ArrayDeque<>();

        int ans = 0;
        int left = 0;
        int lastPrime = -1;
        int secondLastPrime = -1;

        for (int right = 0; right < nums.length; right++) {
            int num = nums[right];
            if (isPrime[num]) {
                secondLastPrime = lastPrime;
                lastPrime = right;

                // 右端扩张
                while (!maxQ.isEmpty() && nums[maxQ.peekLast()] <= num)
                    maxQ.pollLast();
                maxQ.offerLast(right);

                while (!minQ.isEmpty() && nums[minQ.peekLast()] >= num)
                    minQ.pollLast();
                minQ.offerLast(right);

                // 收缩窗口，保证质数极差不超过 k
                while (nums[maxQ.peekFirst()] - nums[minQ.peekFirst()] > k) {
                    if (maxQ.peekFirst() == left)
                        maxQ.pollFirst();
                    if (minQ.peekFirst() == left)
                        minQ.pollFirst();
                    left++;
                }
            }

            // 统计以 right 为右端点的合法子数组
            ans += Math.max(0, secondLastPrime - left + 1);
        }
        return ans;
    }

    private boolean[] sieve() {
        int m = 50000;
        boolean[] isPrime = new boolean[m + 1];
        Arrays.fill(isPrime, true);
        isPrime[0] = isPrime[1] = false;

        for (int i = 2; i * i <= m; i++) {
            if (!isPrime[i]) continue;
            for (int j = i * i; j <= m; j += i) {
                isPrime[j] = false;
            }
        }
        return isPrime;
    }
}