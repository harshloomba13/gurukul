/*
Surrounded Regions

Difficulty: Medium
Pattern: Dfs

Problem: Given an m x n matrix board containing 'X' and 'O', capture
all regions that are 4-directionally surrounded by 'X'. A region is captured
by flipping all 'O's into 'X's in that surrounded region. 'O's connected to
the border are not captured.

Example:
Input:  board = [["X","X","X","X"],["X","O","O","X"],["X","X","O","X"],["X","O","X","X"]]
Output: [["X","X","X","X"],["X","X","X","X"],["X","X","X","X"],["X","O","X","X"]]

Key Logic:
- DFS/BFS from border 'O's mark as safe
- Flip remaining 'O's to 'X'; restore safe marks to 'O'

Time Complexity: O(M * N)
*/

public class SurroundedRegions {
    public static void main(String[] args) {
        // TODO: implement
    }
}
