/*
Longest Univalue Path

Difficulty: Medium
Pattern: Dfs

Problem: Given the root of a binary tree, return the length of the longest
path where each node in the path has the same value. The length is the number
of edges. The path may or may not pass through the root.

Example:
Input:  root = [5,4,5,1,1,null,5]
Output: 2

Key Logic:
- For each node, extend univalue arms from left/right only if child.val == node.val
- Diameter through node = left_arm + right_arm; return max arm upward

Time Complexity: O(N)
*/

public class LongestUnivaluePath {
    public static void main(String[] args) {
        // TODO: implement
    }
}
