class Solution {
    public int minTime(int n, int[][] edges) {
        List<Edge>[] graph = new ArrayList[n];
        for (int i = 0; i < n; i++) graph[i] = new ArrayList<>();
        for (int[] edge : edges) {
            graph[edge[0]].add(new Edge(edge[1], edge[2], edge[3]));
        }
        PriorityQueue<State> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a.dist, b.dist)
        );
        int[] dists = new int[n];
        Arrays.fill(dists, Integer.MAX_VALUE);
        dists[0] = 0;
        pq.offer(new State(0, 0));
        while (!pq.isEmpty()) {
            State curr = pq.poll();
            int u = curr.u;
            int currDist = curr.dist;
            if (currDist > dists[u]) continue;
            for (Edge e : graph[u]) {
                int v = e.to;
                int nextDist = Math.max(e.begin, currDist) + 1;
                if (currDist > e.end || nextDist >= dists[v]) continue;
                dists[v] = nextDist;
                pq.offer(new State(v, nextDist));
            }
        }

        return dists[n - 1] == Integer.MAX_VALUE ? -1 : dists[n - 1];
    }
}

class State {
    int u;
    int dist;
    public State(int u, int dist) {
        this.u = u;
        this.dist = dist;
    }
}

class Edge {
    int to;
    int begin;
    int end;
    public Edge(int to, int begin, int end) {
        this.to = to;
        this.begin = begin;
        this.end = end;
    }
}