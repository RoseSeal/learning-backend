class Solution {
    public int[] popcountDepth(long[] nums, long[][] queries) {
        int n = nums.length;
        int[] depth = new int[n];
        for (int i = 0; i < n; i++) depth[i] = getPopcountDepth(nums[i]);

        int[][] preSums = new int[n + 1][6];
        for (int i = 0; i < n; i++) {
            int k = depth[i];
            preSums[i + 1] = preSums[i].clone();
            preSums[i + 1][k] += 1;
        }

        FenwickTree[] ft = new FenwickTree[6];
        for (int i = 0; i < 6; i++) ft[i] = new FenwickTree(n);

        List<Integer> ans = new ArrayList<>();
        for (long[] query : queries) {
            if (query[0] == 1) {
                int k = (int)query[3];
                int l = (int)query[1];
                int r = (int)query[2];
                int curr = ft[k].rangeSum(l + 1, r + 1)
                    + preSums[r + 1][k] - preSums[l][k];
                ans.add(curr);
            }
            if (query[0] == 2) {
                int i = (int)query[1];
                int from = depth[i];
                int to = getPopcountDepth(query[2]);
                ft[from].update(i + 1, -1);
                ft[to].update(i + 1, 1);
                depth[i] = to;
            }
        }

        return ans.stream().mapToInt(Integer::intValue).toArray();
    }

    private int getPopcountDepth(long num) {
        int k = 0;
        while (num != 1) {
            num = Long.bitCount(num);
            k++;
        }
        return k;
    }
}

class FenwickTree {
    int[] tree;
    int n;

    public FenwickTree(int size) {
        this.n = size;
        this.tree = new int[n + 1];
    }

    public void update(int idx, int delta) {
        while (idx <= n) {
            tree[idx] += delta;
            idx += idx & -idx;
        }
    }

    public int query(int idx) {
        int sum = 0;
        while (idx > 0) {
            sum += tree[idx];
            idx -= idx & -idx;
        }
        return sum;
    }

    public int rangeSum(int l, int r) {
        return query(r) - query(l - 1);
    }
}