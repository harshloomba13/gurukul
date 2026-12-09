/*
Maximal Square

Difficulty: Medium
Pattern: Dynamic Programming

Problem: Given an m x n binary matrix filled with 0's and 1's, find the
largest square containing only 1's and return its area.

Example:
Input:  matrix = [["1","0","1","0","0"],["1","0","1","1","1"],["1","1","1","1","1"],["1","0","0","1","0"]]
Output: 4

Key Logic:
- dp[i][j] = side length of largest square with bottom-right at (i,j)
- = 1 + min(top, left, top-left) when matrix[i][j] == '1'

Time Complexity: O(M * N)
*/

public class MaximalSquare {
    public static void main(String[] args) {
        // TODO: implement
    }
}
