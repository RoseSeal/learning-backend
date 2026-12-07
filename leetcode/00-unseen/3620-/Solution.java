class Solution {
    public int findMaxPathScore(int[][] edges, boolean[] online, long k) {
        int n = online.length;
        List<int[]>[] graph = new ArrayList[n];
        for (int i = 0; i < n; i++) graph[i] = new ArrayList<>();
        int max = 0;
        int min = -1;
        int[] inDegree = new int[n];
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            int cost = edge[2];
            if (!(online[u] && online[v])) continue;
            graph[u].add(new int[]{v, cost});
            max = Math.max(max, cost);
            inDegree[v]++;
        }
        if (inDegree[n - 1] == 0) return -1;

        while (min < max) {
            int mid = min + (max - min + 1) / 2;
            if (check(mid, Arrays.copyOf(inDegree, n), graph, k)) {
                min = mid;
            } else max = mid - 1;
        }
        return max;
    }

    private boolean check(int limit, int[] inDegree, List<int[]>[] graph, long k) {
        int n = inDegree.length;
        Queue<Integer> queue = new ArrayDeque<>();
        long[] dists = new long[n];
        Arrays.fill(dists, k + 1);
        dists[0] = 0;
        for (int i = 0; i < n; i++) {
            if (inDegree[i] == 0) queue.offer(i);
        }
        while (!queue.isEmpty()) {
            int u = queue.poll();
            long d = dists[u];
            for (int[] e : graph[u]) {
                int v = e[0];
                int cost = e[1];
                long dist = d + cost;
                inDegree[v]--;
                if (cost >= limit && dist <= k) {
                    dists[v] = Math.min(dists[v], dist);
                }
                if (inDegree[v] == 0) queue.offer(v);
            }
        }
        return dists[n - 1] < k + 1;
    }
}