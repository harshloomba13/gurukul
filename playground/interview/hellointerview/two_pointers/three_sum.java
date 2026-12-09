/*
3-Sum

Difficulty: Medium
Pattern: Two Pointers

Problem: Given an integer array nums, return all the triplets
[nums[i], nums[j], nums[k]] such that i != j, i != k, and j != k, and
nums[i] + nums[j] + nums[k] == 0.

The solution set must not contain duplicate triplets.

Example:
Input:  nums = [-1,0,1,2,-1,-4]
Output: [[-1,-1,2],[-1,0,1]]

Key Logic:
- Sort the array
- Fix one index i, then two-pointer search on the rest
- Skip duplicate values at i, left, and right

Time Complexity: O(N^2)
*/

public class ThreeSum {
    public static void main(String[] args) {
        // TODO: implement
    }
}
