class Solution {
    public int minTime(int n, int[][] edges, int k) {
        Arrays.sort(edges, (a, b) -> Integer.compare(b[2], a[2]));
        UnionFind uf = new UnionFind(n);

        for (int[] edge : edges) {
            uf.union(edge[0], edge[1]);
            if (uf.getCompount() < k) return edge[2];
        }

        return 0;
    }
}

class UnionFind {
    private int compount;
    private int[] parent;
    private int[] size;

    public UnionFind (int n) {
        compount = n;
        parent = new int[n];
        size = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }
    }

    public int find(int i) {
        return parent[i] == i ? i : (parent[i] = find(parent[i]));
    }

    public boolean union(int i, int j) {
        int pi = find(i);
        int pj = find(j);
        if (pi == pj) return false;
        if (size[pi] < size[pj]) {
            int temp = pi;
            pi = pj;
            pj = temp;
        }
        parent[pj] = pi;
        compount--;
        size[pi] += size[pj];
        return true;
    }

    public int getCompount() {
        return compount;
    }
}