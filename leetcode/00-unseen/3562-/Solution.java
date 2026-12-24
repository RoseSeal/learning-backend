class Solution {
    record DpResult(int[] noDiscount, int[] withDiscount) {}
    private List<Integer>[] tree;
    private int[] present;
    private int[] future;
    private int budget;

    public int maxProfit(int n, int[] present, int[] future, int[][] hierarchy, int budget) {
        tree = new ArrayList[n];
        this.present = present;
        this.future = future;
        this.budget = budget;
        for (int i = 0; i < n; i++) tree[i] = new ArrayList<>();
        for (int[] e : hierarchy) tree[e[0] - 1].add(e[1] - 1);
        DpResult ans = count(0);
        return ans.noDiscount()[budget];
    }

    private DpResult count(int curr) {
        int[] resNoDiscount = new int[budget + 1];
        int[] resWithDiscount = new int[budget + 1];

        for (int child : tree[curr]) {
            DpResult childDp = count(child);
            resNoDiscount = merge(resNoDiscount, childDp.noDiscount());
            resWithDiscount = merge(resWithDiscount, childDp.withDiscount());
        }

        int fullCost = present[curr];
        int halfCost = present[curr] / 2;
        for (int c = budget; c >= 0; c--) {
            int skip = resNoDiscount[c]; // 不买自己的收益，此时儿子无折扣

            // 1. curr 自己无折扣
            resNoDiscount[c] = Math.max(
                skip, // 不买自己
                c < fullCost ? 0 :
                resWithDiscount[c - fullCost] + future[curr] - fullCost // 买自己
            );

            // 2. curr 自己有折扣
            resWithDiscount[c] = Math.max(
                skip, // 不买自己
                c < halfCost ? 0 :
                resWithDiscount[c - halfCost] + future[curr] - halfCost // 买自己
            );
        }

        return new DpResult(resNoDiscount, resWithDiscount);
    }

    private int[] merge(int[] a, int[] b) {
        for (int i = budget; i >= 0; i--) {
            for (int j = budget - i; j >= 0; j--) {
                a[i + j] = Math.max(a[i + j], a[i] + b[j]);
            }
        }
        return a;
    }
}
