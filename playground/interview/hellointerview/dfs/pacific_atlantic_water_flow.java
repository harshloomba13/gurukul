/*
Pacific Atlantic Water Flow

Difficulty: Medium
Pattern: Dfs

Problem: There is an m x n rectangular island that borders both the
Pacific Ocean and Atlantic Ocean. heights[r][c] is the height above sea level.
Rain water can flow to neighboring cells in four directions if the neighbor's
height is less than or equal to the current cell's height. Return a list of
grid coordinates where water can flow to both the Pacific and Atlantic oceans.

Example:
Input:  heights = [[1,2,2,3,5],[3,2,3,4,4],[2,4,5,3,1],[6,7,1,4,5],[5,1,1,2,4]]
Output: [[0,4],[1,3],[1,4],[2,2],[3,0],[3,1],[4,0]]

Key Logic:
- Reverse thinking: DFS/BFS inland from Pacific borders and Atlantic borders
- Cells reachable from both oceans are the answer

Time Complexity: O(M * N)
*/

public class PacificAtlanticWaterFlow {
    public static void main(String[] args) {
        // TODO: implement
    }
}
