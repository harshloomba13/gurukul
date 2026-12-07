/*
Longest Increasing Path in a Matrix

Problem: Given an m x n matrix of integers, find the length of the longest
increasing path. From each cell, you can move to any of the 4 adjacent cells
(up, down, left, right) if the value is strictly greater. A cell cannot be
visited more than once in a path.

Key Logic (DFS + Memoization):
- For each cell, explore all 4 directions recursively
- Only move if neighbor value > current cell value
- Memoize the longest path length starting from each cell
- Final answer for a cell = 1 + max(valid directions)
- Invalid direction returns 0

Time Complexity: O(M x N) — each cell computed once
*/

public class longest_increasing_path_in_matrix {
    public static void main(String[] args) {
        // TODO: implement longestIncreasingPath
        int[][] matrix = {{9,9,4},{6,6,8},{2,1,1}};
        int[][] dp = new int[matrix.length][matrix[0].length];
        int max = 0;
        for(int i = 0; i < matrix.length; i++) {
            for(int j = 0; j < matrix[i].length; j++) {
                max = Math.max(max, longestIncreasingPath(matrix, i, j, dp));
            }
        }
        System.out.println(max);
    }

    public static int longestIncreasingPath(int[][] matrix, int i, int j, int[][] dp) {
        if(matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return 0;
        }
        if(dp[i][j] != 0) {
            return dp[i][j];
        }
        int max = 0;
        if(i + 1 < matrix.length && matrix[i + 1][j] > matrix[i][j]) {
            max = Math.max(max, longestIncreasingPath(matrix, i + 1, j, dp));
        }
        if(i - 1 >= 0 && matrix[i - 1][j] > matrix[i][j]) {
            max = Math.max(max, longestIncreasingPath(matrix, i - 1, j, dp));
        }
        if(j + 1 < matrix[0].length && matrix[i][j + 1] > matrix[i][j]) {
            max = Math.max(max, longestIncreasingPath(matrix, i, j + 1, dp));
        }
        if(j - 1 >= 0 && matrix[i][j - 1] > matrix[i][j]) {
            max = Math.max(max, longestIncreasingPath(matrix, i, j - 1, dp));
        }
        dp[i][j] = max + 1;
        return dp[i][j];
    }

}
