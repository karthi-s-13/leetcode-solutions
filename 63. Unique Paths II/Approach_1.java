class Solution {
    private int move(int row, int col,int[][]obs, int[][] dp){
        if(row < 0 || col < 0 || obs[row][col] == 1) return 0;
        if(row == 0 && col == 0) return 1;
        if(dp[row][col] != -1) return dp[row][col];
        int top = move(row-1, col, obs, dp);
        int left = move(row, col-1, obs, dp);
        return dp[row][col] = top + left;
    }
    public int uniquePathsWithObstacles(int[][] obs) {
        int row = obs.length;
        int col = obs[0].length;
        int[][] dp = new int[row+1][col+1];
        for(int[] i : dp){
            Arrays.fill(i,-1);
        }
        return dp[0][0] = move(row-1, col-1,obs,dp);
    }
}