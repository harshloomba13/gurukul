/*
Unique Paths

Difficulty: Medium
Pattern: Dynamic Programming

Problem: There is a robot on an m x n grid, starting at top-left
(0, 0). The robot can only move either down or right at any point in time.
The robot is trying to reach bottom-right (m - 1, n - 1). How many unique
paths are there?

Example:
Input:  m = 3, n = 7
Output: 28

Key Logic:
- dp[r][c] = dp[r-1][c] + dp[r][c-1]
- First row/col are 1

Time Complexity: O(M * N)
*/

public class UniquePaths {
    public static void main(String[] args) {
        // TODO: implement
    }
}
