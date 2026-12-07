/*
All Nodes Distance K in Binary Tree

Problem: Given the root of a binary tree, the value of a target node target, and
an integer k, return an array of the values of all nodes that have a distance k
from the target node.

You can return the answer in any order.

Example:
Input:  root = [3,5,1,6,2,0,8,null,null,7,4], target = 5, k = 2
Output: [7,4,1]
*/

/*
        3
       / \
     5     1
    / \   / \
   6   2 0   8
      / \
     7   4
*/

import java.util.ArrayList;
import java.util.List;

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
    }
}

public class AllNodesDistanceKInBinaryTree {
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        List<Integer> result = new ArrayList<>();
        search(root, target, k, result);
        return result;
    }

    // Distance from this node to target, or -1 if target is not in this subtree.
    private int search(TreeNode root, TreeNode target, int k, List<Integer> result) {
        if (root == null) {
            return -1;
        }
        if (root == target) {
            collect(root, k, result);
            return 0;
        }

        int left = search(root.left, target, k, result);
        int right = search(root.right, target, k, result);

        if (left != -1) {
            if (left + 1 == k) {
                result.add(root.val);
            } else {
                collect(root.right, k - left - 2, result);
            }
            return left + 1;
        }
        if (right != -1) {
            if (right + 1 == k) {
                result.add(root.val);
            } else {
                collect(root.left, k - right - 2, result);
            }
            return right + 1;
        }
        return -1;
    }

    private void collect(TreeNode node, int dist, List<Integer> result) {
        if (node == null || dist < 0) {
            return;
        }
        if (dist == 0) {
            result.add(node.val);
            return;
        }
        collect(node.left, dist - 1, result);
        collect(node.right, dist - 1, result);
    }

    public static void main(String[] args) {
        TreeNode n7 = new TreeNode(7);
        TreeNode n4 = new TreeNode(4);
        TreeNode n2 = new TreeNode(2);
        n2.left = n7;
        n2.right = n4;
        TreeNode n6 = new TreeNode(6);
        TreeNode n5 = new TreeNode(5);
        n5.left = n6;
        n5.right = n2;
        TreeNode n0 = new TreeNode(0);
        TreeNode n8 = new TreeNode(8);
        TreeNode n1 = new TreeNode(1);
        n1.left = n0;
        n1.right = n8;
        TreeNode n3 = new TreeNode(3);
        n3.left = n5;
        n3.right = n1;

        System.out.println(new AllNodesDistanceKInBinaryTree().distanceK(n3, n5, 2));
    }
}
