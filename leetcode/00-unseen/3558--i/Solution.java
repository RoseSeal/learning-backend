class Solution {
    private final static int MOD = 1_000_000_007;

    public int assignEdgeWeights(int[][] edges) {
        return powTwo(maxDepth(edges) - 1);
    }

    private int powTwo(int n) {
        long res = 1, base = 2;
        while (n > 0) {
            if ((n & 1) == 1) res = res * base % MOD;
            base = base * base % MOD;
            n >>= 1;
        }
        return (int) res;
    }

    public int maxDepth(int[][] edges) {
        int n = edges.length + 1;
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            int u = e[0] - 1, v = e[1] - 1;
            graph.get(u).add(v);
            graph.get(v).add(u);
        }

        boolean[] visited = new boolean[n];
        Queue<Integer> queue = new ArrayDeque<>();
        queue.offer(0);
        visited[0] = true;
        int depth = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                int u = queue.poll();
                for (int v : graph.get(u)) {
                    if (!visited[v]) {
                        visited[v] = true;
                        queue.offer(v);
                    }
                }
            }
            depth++;
        }

        return depth - 1;
    }
}
