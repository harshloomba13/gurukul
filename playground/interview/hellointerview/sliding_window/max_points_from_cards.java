/*
Max Points You Can Obtain From Cards

Difficulty: Medium
Pattern: Sliding Window

Problem: There are several cards arranged in a row, and each card has an
associated number of points. You can take exactly k cards from either the
beginning or the end of the row. Return the maximum score you can obtain.

Example:
Input:  cardPoints = [1,2,3,4,5,6,1], k = 3
Output: 12
Explanation: take the last three cards [5,6,1], or mix ends such as
[1] from the left and [6,1] from the right — best total is 12.

Key Logic:
- Total of first k cards is one candidate
- Then repeatedly replace one left-taken card with one from the right
- Track the maximum among the k+1 windows

Time Complexity: O(K)
*/

public class MaxPointsFromCards {
    public static void main(String[] args) {
        // TODO: implement
    }
}
