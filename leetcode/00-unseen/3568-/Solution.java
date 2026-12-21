class Solution {
    private final int[][] DIRS = {
        {-1, 0}, {1, 0}, {0, -1}, {0, 1}
    };

    public int minMoves(String[] classroom, int energy) {
        int n = classroom.length;
        int m = classroom[0].length();
        int[][] garbageId = new int[n][m];
        for (int i = 0; i < n; i++) Arrays.fill(garbageId[i], -1);
        int total = 0;
        Queue<State> queue = new ArrayDeque<>();
        State start = null;
        for (int i = 0; i < n; i++) {
            String row = classroom[i];
            for (int j = 0; j < m; j++) {
                char c = row.charAt(j);
                if (c == 'L') garbageId[i][j] = total++;
                if (c == 'S') start = new State(i, j, energy, 0);
            }
        }
        if (total == 0) return 0;
        int fullMask = (1 << total) - 1;
        int[][][] maxEnergy = new int[n][m][1 << total];
        maxEnergy[start.i][start.j][0] = energy;
        queue.offer(start);
        int step = 1;

        while (!queue.isEmpty()) {
            int len = queue.size();
            for (int idx = 0; idx < len; idx++) {
                State curr = queue.poll();
                int i = curr.i;
                int j = curr.j;
                int currEnergy = curr.energy;
                int currMask = curr.mask;
                for (int[] dir : DIRS) {
                    int ni = i + dir[0];
                    int nj = j + dir[1];
                    if (ni < 0 || ni >= n || nj < 0 || nj >= m) continue;

                    char c = classroom[ni].charAt(nj);
                    if (c == 'X') continue;

                    int nextEnergy = c == 'R' ? energy : currEnergy - 1;
                    int nextMask = currMask;

                    if (c == 'L') {
                        nextMask |= 1 << garbageId[ni][nj];
                        if (nextMask == fullMask) return step;
                    }

                    if (nextEnergy == 0) continue;

                    if (nextEnergy > maxEnergy[ni][nj][nextMask]) {
                        maxEnergy[ni][nj][nextMask] = nextEnergy;
                        queue.offer(new State(ni, nj, nextEnergy, nextMask));
                    }
                }
            }
            step++;
        }

        return -1;
    }

    private static class State {
        final int i;
        final int j;
        final int energy;
        final int mask;

        State(int i, int j, int energy, int mask) {
            this.i = i;
            this.j = j;
            this.energy = energy;
            this.mask = mask;
        }
    }
}
