/*
Reverse Nodes in k-Group

Problem: Given a linked list, reverse the nodes of the list k at a time and return
the modified list. If the number of nodes is not a multiple of k, leave the
remaining nodes as is.

Example:
Input:  1 -> 2 -> 3 -> 4 -> 5 -> 6, k = 2
Output: 2 -> 1 -> 4 -> 3 -> 6 -> 5

Key Logic:
- Find the start and end of each group of k nodes
- Reverse the group
- Connect groups properly
- If remaining nodes < k, leave them as-is

Time Complexity: O(N) — each node visited once
*/

public class ReverseNodesInKGroup {
    public static void main(String[] args) {
        // TODO: implement reverseKGroup
    }
}
