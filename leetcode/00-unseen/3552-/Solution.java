class Solution {
    record State(int row, int col) {}
    private final static int[][] DIRS = {
        {-1, 0}, {1, 0}, {0, -1}, {0, 1}
    };
    private Queue<State> queue;
    private boolean[][] visited;
    private List<List<State>> portals;

    public int minMoves(String[] matrix) {
        int n = matrix[0].length();
        int m = matrix.length;
        portals = new ArrayList<>();
        for (int i = 0; i < 26; i++) portals.add(new ArrayList<>());
        for (int j = 0; j < m; j++) {
            for (int i = 0; i < n; i++) {
                int c = matrix[j].charAt(i) - 'A';
                if (c < 0 || c >= 26) continue;
                portals.get(c).add(new State(j, i));
            }
        }

        queue = new ArrayDeque<>();
        visited = new boolean[m][n];
        visit(0, 0, matrix[0].charAt(0));
        if (visited[m - 1][n - 1]) return 0;
        int dist = 1;
        while (!queue.isEmpty()) {
            int len = queue.size();
            for (int idx = 0; idx < len; idx++) {
                State curr = queue.poll();
                int row = curr.row();
                int col = curr.col();
                for (int[] dir : DIRS) {
                    int nextRow = row + dir[0];
                    int nextCol = col + dir[1];
                    if (nextRow < 0 || nextRow >= m || 
                        nextCol < 0 || nextCol >= n || 
                        visited[nextRow][nextCol]) continue;
                    char c = matrix[nextRow].charAt(nextCol);
                    if (c == '#') continue;
                    visit(nextRow, nextCol, c);
                    if (visited[m - 1][n - 1]) return dist;
                }
            }
            dist++;
        }

        return -1;
    }

    private void visit(int row, int col, char c) {
        if (c == '.') {
            queue.offer(new State(row, col));
            visited[row][col] = true;
        } else {
            for (State s : portals.get(c - 'A')) {
                queue.offer(s);
                visited[s.row()][s.col()] = true;
            }
        }
    }
}
