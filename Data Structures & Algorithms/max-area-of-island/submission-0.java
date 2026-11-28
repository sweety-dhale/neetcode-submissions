class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int res = 0, area = 0;

        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(grid[i][j]==1){
                    area = findArea(i, j, m, n, grid);
                    res = Math.max(res, area);
                }
            }
        }
        return res;
    }

    private int findArea(int i, int j, int m, int n, int[][] grid){
        int area = 0;
        if(i<0 || i>=m || j<0 || j>=n)
            return 0;
        if(grid[i][j]==1){
            grid[i][j] = 0;
            area = 1 + findArea(i-1, j, m, n, grid)
                + findArea(i, j-1, m, n, grid)
                + findArea(i+1, j, m, n, grid)
                + findArea(i, j+1, m, n, grid);
        }
        return area;
    }
}
