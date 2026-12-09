/*
Longest Increasing Subsequence

Difficulty: Medium
Pattern: Dynamic Programming

Problem: Given an integer array nums, return the length of the longest
strictly increasing subsequence.

Example:
Input:  nums = [10,9,2,5,3,7,101,18]
Output: 4
Explanation: [2,3,7,101]

Key Logic:
- O(N^2) DP: dp[i] = 1 + max(dp[j]) for j < i with nums[j] < nums[i]
- O(N log N): patience sorting / tails binary search

Time Complexity: O(N log N) optimal
*/

public class LongestIncreasingSubsequence {
    public static void main(String[] args) {
        // TODO: implement
    }
}
