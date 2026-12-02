class Solution {
    public int minJumps(int[] nums) {
        int n = nums.length;
        Map<Integer, List<Integer>> jumps = buildJumps(nums);
        boolean[] visit = new boolean[n];
        Queue<Integer> queue = new LinkedList<>();
        int dist = 0;
        visit[0] = true;
        queue.offer(0);

        while (!visit[n - 1]) {
            int len = queue.size();
            for (int idx = 0; idx < len; idx++) {
                int curr = queue.poll();
                if (curr - 1 >= 0 && !visit[curr - 1]) {
                    visit[curr - 1] = true;
                    queue.offer(curr - 1);
                }
                if (curr + 1 < n && !visit[curr + 1]) {
                    visit[curr + 1] = true;
                    queue.offer(curr + 1);
                }
                int val = nums[curr];
                List<Integer> indices = jumps.remove(val);
                if (indices != null) {
                    for (int next : indices) {
                        if (!visit[next]) {
                            visit[next] = true;
                            queue.offer(next);
                        }
                    }
                }
            }
            dist++;
        }

        return dist;
    }

    private int[] sieve(int m) {
        int[] spf = new int[m + 1];

        for (int i = 2; i <= m; i++) {
            if (spf[i] != 0) continue;

            spf[i] = i;
            if (i > m / i) continue;

            for (int j = i * i; j <= m; j += i) {
                if (spf[j] == 0) {
                    spf[j] = i;
                }
            }
        }
        return spf;
    }

    private Map<Integer, List<Integer>> buildJumps(int[] nums) {
        int max = 0;
        for (int num : nums) max = Math.max(num, max);
        int[] spf = sieve(max);

        Map<Integer, List<Integer>> jumps = new HashMap<>();
        for (int num : nums) {
            if (spf[num] == num) {
                jumps.computeIfAbsent(num, k -> new ArrayList<>());
            }
        }

        for (int i = 0; i < nums.length; i++) {
            int val = nums[i];
            for (int prime : factorize(val, spf)) {
                List<Integer> indices = jumps.get(prime);
                if (indices != null) indices.add(i);
            }
        }
        return jumps;
    }

    private List<Integer> factorize(int x, int[] spf) {
        List<Integer> factors = new ArrayList<>();

        while (x > 1) {
            int p = spf[x];
            factors.add(p);
            while (x % p == 0) {
                x /= p;
            }
        }

        return factors;
    }
}