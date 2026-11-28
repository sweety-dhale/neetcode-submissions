class Solution {
    private int INF = 2147483647;
    private boolean vis[][];
    private Queue<Pair> q;

    private class Pair {
        int k, v, d;

        public Pair(int k, int v, int d){
            this.k = k;
            this.v = v;
            this.d = d;
        }
    }

    public void islandsAndTreasure(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        vis = new boolean[m][n];
        q = new ArrayDeque<>();

        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(grid[i][j]==0)
                    q.offer(new Pair(i, j, 0));
            }
        }

        if(q.isEmpty())
            return;

        while(!q.isEmpty()){
            Pair p = q.poll();
            minDistance(p, m, n, grid);
        }
    }

    private void minDistance(Pair p, int m, int n, int[][] grid){
        int i = p.k, j = p.v, d = p.d;
        if(i<0 || i>=m || j<0 || j>=n || vis[i][j] || grid[i][j]==-1)
            return;

        vis[i][j] = true;
        grid[i][j] = Math.min(d, grid[i][j]);
        q.offer(new Pair(i-1, j, d+1));
        q.offer(new Pair(i, j-1, d+1));
        q.offer(new Pair(i+1, j, d+1));
        q.offer(new Pair(i, j+1, d+1));
    }
}
