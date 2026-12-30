class Solution {
    private record Edge(int to, int w) {}

    public int maxWeight(int n, int[][] edges, int k, int t) {
        if (k == 0) return 0;
        int ans = -1;

        List<Set<Integer>> dp = new ArrayList<>();
        int[] inDegree = new int[n];
        List<List<Edge>> graph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
            dp.add(new HashSet<>());
            dp.get(i).add(0);
        }

        for (int[] edge : edges) {
            graph.get(edge[0]).add(new Edge(edge[1], edge[2]));
            inDegree[edge[1]]++;
        }

        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            if (inDegree[i] == 0) queue.offer(i);
        }

        while (!queue.isEmpty()) {
            int curr = queue.poll();
            Set<Integer> states = dp.get(curr);

            for (Edge e : graph.get(curr)) {
                int to = e.to();
                Set<Integer> next = dp.get(to);

                for (int state : states) {
                    int i = state / t;
                    int sum = state % t + e.w();
                    if (sum >= t) continue;

                    if (i + 1 == k) {
                        ans = Math.max(ans, sum);
                    } else {
                        next.add((i + 1) * t + sum);
                    }
                }

                if (--inDegree[to] == 0) queue.offer(to);
            }

            dp.set(curr, null);
        }

        return ans;
    }
}
