/*
Rotting Oranges

Difficulty: Medium
Pattern: Bfs

Problem: You are given an m x n grid where each cell can have:
0 empty, 1 fresh orange, 2 rotten orange. Every minute, any fresh orange that
is 4-directionally adjacent to a rotten orange becomes rotten. Return the
minimum number of minutes that must elapse until no cell has a fresh orange.
If impossible, return -1.

Example:
Input:  grid = [[2,1,1],[1,1,0],[0,1,1]]
Output: 4

Key Logic:
- Multi-source BFS from all initially rotten oranges
- Track minutes and remaining fresh count

Time Complexity: O(M * N)
*/

public class RottingOranges {
    public static void main(String[] args) {
        // TODO: implement
    }
}
