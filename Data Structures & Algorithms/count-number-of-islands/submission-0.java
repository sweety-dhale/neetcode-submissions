class Solution {
    public int numIslands(char[][] grid) {
        int n = grid.length, m = grid[0].length;
        int res = 0;

        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                if(grid[i][j] == '1') {
                    res++;
                    explore(i, j, n, m, grid);
                }
            }
        }
        return res;
    }

    private void explore(int i, int j, int n, int m, char[][] grid) {
        if(i<0 || i>=n || j<0 || j>=m)
            return;
        if(grid[i][j]=='1'){
            grid[i][j] = '0';
            explore(i-1, j, n, m, grid);
            explore(i, j-1, n, m, grid);
            explore(i+1, j, n, m, grid);
            explore(i, j+1, n, m, grid);
        }
    }
}
