class Solution {
    private int move(int row, int col, int[][] dp){
        if(row == 0 && col == 0) return 1;
        if(row < 0 || col < 0) return 0;
        if(dp[row][col] != -1) return dp[row][col];
        int top = move(row-1, col, dp);
        int left = move(row, col -1, dp);
        return dp[row][col] = top + left;
    }
    public int uniquePaths(int m, int n) {
        int[][] dp = new int[m+1][n+1];
        for(int[] row : dp){
            Arrays.fill(row, -1);
        }
        return dp[0][0] = move(m-1, n-1, dp);
    }
}