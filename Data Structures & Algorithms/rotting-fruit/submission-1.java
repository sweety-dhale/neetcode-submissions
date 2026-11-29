class Solution {
    private boolean[][] vis;
    Queue<Cell> q;

    private class Cell {
        int r, c, d;
        public Cell(int r, int c, int d) {
            this.r = r;
            this.c = c;
            this.d = d;
        }
    }

    public int orangesRotting(int[][] grid) {
        int m = grid.length, n = grid[0].length;

       q = new ArrayDeque<>();
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(grid[i][j]==2){
                    q.offer(new Cell(i, j, 0));
                }
            }
        }

        vis = new boolean[m][n];
        int minD = 0;
        while(!q.isEmpty()){
            Cell cell = q.poll();
            minD = explore(cell, m, n, grid);
        }

        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(grid[i][j]==1){
                    return -1;
                }
            }
        }

        return minD;
    }

    public int explore(Cell cell, int m, int n, int[][] grid) {
        int i=cell.r, j=cell.c, d=cell.d;
        
        if(i<0 || i>=m || j<0 || j>=n || vis[i][j] || grid[i][j]==0)
            return d-1;
        
        vis[i][j]=true;
        grid[i][j]=2;
        q.offer(new Cell(i-1, j, d+1));
        q.offer(new Cell(i, j-1, d+1));
        q.offer(new Cell(i+1, j, d+1));
        q.offer(new Cell(i, j+1, d+1));
        return d;
    }
}
