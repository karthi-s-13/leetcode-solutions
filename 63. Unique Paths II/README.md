# 63. Unique Paths II

### Difficulty: Medium

## Description
You are given an m x n integer array grid. There is a robot initially located at the top-left corner (i.e., grid[0][0]). The robot tries to move to the bottom-right corner (i.e., grid[m - 1][n - 1]). The robot can only move either down or right at any point in time.

An obstacle and space are marked as 1 or 0 respectively in grid. A path that the robot takes cannot include any square that is an obstacle.

Return the number of possible unique paths that the robot can take to reach the bottom-right corner.

The testcases are generated so that the answer will be less than or equal to 2 * 109.

 
Example 1:


Input: obstacleGrid = [[0,0,0],[0,1,0],[0,0,0]]
Output: 2
Explanation: There is one obstacle in the middle of the 3x3 grid above.
There are two ways to reach the bottom-right corner:
1. Right -> Right -> Down -> Down
2. Down -> Down -> Right -> Right


Example 2:


Input: obstacleGrid = [[0,1],[0,0]]
Output: 1


 
Constraints:


	m == obstacleGrid.length
	n == obstacleGrid[i].length
	1 <= m, n <= 100
	obstacleGrid[i][j] is 0 or 1.

## Submission Details
- **Status**: Accepted
- **Runtime**: 0 ms
- **Memory**: 43172000
- **Language**: java

## Code
```java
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
```
