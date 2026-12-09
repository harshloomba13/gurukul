/*
Flood Fill

Difficulty: Easy
Pattern: Dfs

Problem: An image is represented by an m x n integer grid image where
image[i][j] represents the pixel value. You are also given three integers
sr, sc, and color. Perform a flood fill starting from image[sr][sc]: change
the starting pixel and all 4-directionally connected pixels of the same
original color to color. Return the modified image.

Example:
Input:  image = [[1,1,1],[1,1,0],[1,0,1]], sr = 1, sc = 1, color = 2
Output: [[2,2,2],[2,2,0],[2,0,1]]

Key Logic:
- DFS/BFS from (sr, sc); stop if already the target color
- Recolor neighbors matching the original color

Time Complexity: O(M * N)
*/

public class FloodFill {
    public static void main(String[] args) {
        // TODO: implement
    }
}
