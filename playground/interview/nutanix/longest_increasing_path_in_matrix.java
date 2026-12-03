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

public class LongestIncreasingPathInMatrix {
    public static void main(String[] args) {
        // TODO: implement longestIncreasingPath
    }
}
