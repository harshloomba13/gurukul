/*
Number of Islands

Problem: Given an m x n 2D binary grid which represents a map of '1's (land) and
'0's (water), return the number of islands.

An island is surrounded by water and is formed by connecting adjacent lands
horizontally or vertically. You may assume all four edges of the grid are
surrounded by water.

Example:
Input:
  [
    ["1","1","0","0","0"],
    ["1","1","0","0","0"],
    ["0","0","1","0","0"],
    ["0","0","0","1","1"]
  ]
Output: 3
*/

public class NumberOfIslands {
    public static void main(String[] args) {
        // TODO: implement numIslands
        char[][] grid = {
            {'1','1','0','0','0'},
            {'1','1','0','0','0'},
            {'0','0','1','0','0'},
            {'0','0','0','1','1'}
        };
        int count = 0;
        for(int i = 0; i < grid.length; i++) {
            for(int j = 0; j < grid[i].length; j++) {
                if(grid[i][j] == '1') {
                    numIslands(grid, i, j);
                    count++;
                }
            }
        }
        System.out.println(count);
    }

    public static void numIslands(char[][] grid, int i, int j) {

      if(i < 0 || i >= grid.length || j < 0 || j >= grid[i].length || grid[i][j] == '0') 
        return;

      grid[i][j] = '0';
      numIslands(grid, i + 1, j);
      numIslands(grid, i - 1, j);
      numIslands(grid, i, j + 1);
      numIslands(grid, i, j - 1);
    }
}
