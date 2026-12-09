/*
Path Sum II

Difficulty: Medium
Pattern: Dfs

Problem: Given the root of a binary tree and an integer targetSum, return
all root-to-leaf paths where the sum of the node values equals targetSum. Each
path should be returned as a list of the node values.

Example:
Input:  root = [5,4,8,11,null,13,4,7,2,null,null,5,1], targetSum = 22
Output: [[5,4,11,2],[5,8,4,5]]

Key Logic:
- Backtracking DFS: append node, recurse, pop
- At leaf with remaining sum match, copy path to answer

Time Complexity: O(N^2) worst case from path copies
*/

public class PathSumII {
    public static void main(String[] args) {
        // TODO: implement
    }
}
