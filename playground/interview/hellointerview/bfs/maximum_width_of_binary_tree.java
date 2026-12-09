/*
Maximum Width of Binary Tree

Difficulty: Medium
Pattern: Bfs

Problem: Given the root of a binary tree, return the maximum width of
the tree. The width of one level is defined as the length between the
end-nodes (the leftmost and rightmost non-null nodes), where null nodes
between the end-nodes that would be present in a complete binary tree are also
counted.

Example:
Input:  root = [1,3,2,5,3,null,9]
Output: 4

Key Logic:
- BFS with positional indices (heap-style: left=2*i, right=2*i+1)
- Width of level = last_index - first_index + 1

Time Complexity: O(N)
*/

public class MaximumWidthOfBinaryTree {
    public static void main(String[] args) {
        // TODO: implement
    }
}
