/*
Calculate Tilt

Difficulty: Easy
Pattern: Dfs

Problem: Given the root of a binary tree, return the sum of every node's
tilt. The tilt of a node is the absolute difference between the sum of all
values in its left subtree and the sum of all values in its right subtree.
Null children contribute 0.

Example:
Input:  root = [1,2,3]
Output: 1
Explanation: tilt(2)=0, tilt(3)=0, tilt(1)=|2-3|=1; total=1

Key Logic:
- Postorder: return subtree sum while accumulating |leftSum - rightSum|

Time Complexity: O(N)
*/

public class CalculateTilt {
    public static void main(String[] args) {
        // TODO: implement
    }
}
