class Solution {
    public int minTime(String s, int[] order, int k) {
        int n = order.length;
        int[] prev = new int[n];
        int[] next = new int[n];
        int[] lower = new int[n];
        int[] bigger = new int[n];

        for (int x = 0; x < n; x++) {
            prev[x] = x - 1;
            next[x] = x + 1;
        }

        for (int i = n - 1; i >= 0; i--) {
            int x = order[i];
            lower[i] = prev[x];
            bigger[i] = next[x];

            int p = prev[x];
            int q = next[x];
            if (p != -1) next[p] = q;
            if (q != n) prev[q] = p;
        }

        long curr = 0;
        for(int i = 0; i < n; i++) {
            int num = order[i];
            curr += 1L * (num - lower[i]) * (bigger[i] - num);
            if (curr >= k) return i;
        }

        return -1;
    }
}