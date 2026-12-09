/*
Diameter of a Binary Tree

Difficulty: Easy
Pattern: Dfs

Problem: Given the root of a binary tree, return the length of the
diameter of the tree. The diameter is the length of the longest path between
any two nodes. This path may or may not pass through the root. Length is the
number of edges between them.

Example:
Input:  root = [1,2,3,4,5]
Output: 3

Key Logic:
- For each node, candidate diameter = left_depth + right_depth
- Return depth = 1 + max(left, right) while tracking global max

Time Complexity: O(N)
*/

public class DiameterOfBinaryTree {
    public static void main(String[] args) {
        // TODO: implement
    }
}
