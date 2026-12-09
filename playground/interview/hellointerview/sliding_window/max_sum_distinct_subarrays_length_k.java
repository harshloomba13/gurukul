/*
Max Sum of Distinct Subarrays Length K

Difficulty: Medium
Pattern: Sliding Window

Problem: You are given an integer array nums and an integer k. Find the
maximum subarray sum of all subarrays of length k that contain all distinct
elements. If no such subarray exists, return 0.

Example:
Input:  nums = [1,5,4,2,9,9,9], k = 3
Output: 15
Explanation: [5,4,2] sums to 15 and has distinct values.

Key Logic:
- Sliding window of size k with a frequency map / set
- Only consider a window when it has exactly k distinct values
- Track the maximum valid window sum

Time Complexity: O(N)
*/

public class MaxSumDistinctSubarraysLengthK {
    public static void main(String[] args) {
        // TODO: implement
    }
}
