class Solution {
    private int move(int[][] grid, int row, int col, int[][] dp){
        if(row == 0 && col == 0) return grid[row][col];
        if(row < 0 || col < 0) return Integer.MAX_VALUE;
        if(dp[row][col] != -1) return dp[row][col];
        int top = move(grid, row - 1, col, dp);
        int left=  move(grid, row, col - 1, dp);
        return dp[row][col]=grid[row][col] + Math.min(top, left);
    }
    public int minPathSum(int[][] grid) {
        int row = grid.length;
        int col = grid[0].length;
        int[][]dp = new int[row+1][col+1];
        for(int[] i : dp){
            Arrays.fill(i, -1);
        }
        return dp[0][0] = move(grid,row-1, col-1, dp);
    }
}