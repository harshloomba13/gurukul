/*
Counting Bits

Difficulty: Easy
Pattern: Dynamic Programming

Problem: Given an integer n, return an array ans of length n + 1 such
that for each i (0 <= i <= n), ans[i] is the number of 1's in the binary
representation of i.

Example:
Input:  n = 5
Output: [0,1,1,2,1,2]

Key Logic:
- DP: ans[i] = ans[i >> 1] + (i & 1)

Time Complexity: O(N)
*/

public class CountingBits {
    public static void main(String[] args) {
        // TODO: implement
    }
}
