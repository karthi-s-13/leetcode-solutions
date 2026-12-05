# 64. Minimum Path Sum

### Difficulty: Medium

## Description
Given a m x n grid filled with non-negative numbers, find a path from top left to bottom right, which minimizes the sum of all numbers along its path.

Note: You can only move either down or right at any point in time.

 
Example 1:


Input: grid = [[1,3,1],[1,5,1],[4,2,1]]
Output: 7
Explanation: Because the path 1 → 3 → 1 → 1 → 1 minimizes the sum.


Example 2:


Input: grid = [[1,2,3],[4,5,6]]
Output: 12


 
Constraints:


	m == grid.length
	n == grid[i].length
	1 <= m, n <= 200
	0 <= grid[i][j] <= 200

## Submission Details
- **Status**: Accepted
- **Runtime**: 1
- **Memory**: 50032000
- **Language**: java

## Code
```java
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
```
