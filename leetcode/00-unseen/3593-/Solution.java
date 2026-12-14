class Solution {
    private int ans;
    private List<Integer>[] childs;
    private int[] cost;
    public int minIncrease(int n, int[][] edges, int[] cost) {
        this.cost = cost;
        ans = 0;
        buildTree(edges, n);
        getCost(0, -1);
        return ans;
    }

    private void buildTree(int[][] edges, int n) {
        childs = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            childs[i] = new ArrayList<>();
        }

        for (int[] e : edges) {
            childs[e[0]].add(e[1]);
            childs[e[1]].add(e[0]);
        }
    }

    private long getCost(int curr, int p) {
        long childCost = 0;
        List<Integer> child = childs[curr];
        int diff = 0;
        boolean passP = false;
        for (int idx = 0; idx < child.size(); idx++) {
            int c = child.get(idx);
            if (c == p) {
                passP = true;
                continue;
            }
            long nextCost = getCost(c, curr);
            if (childCost == 0) {
                childCost = nextCost;
            } else if (childCost > nextCost) {
                diff++;
            } else if (childCost < nextCost) {
                diff = idx;
                if (passP) diff--;
                childCost = nextCost;
            }
        }
        ans += diff;
        return cost[curr] + childCost;
    }
}