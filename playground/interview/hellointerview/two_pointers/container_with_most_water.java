/*
Container With Most Water

Difficulty: Medium
Pattern: Two Pointers

Problem: You are given an integer array height of length n. There are n
vertical lines drawn such that the two endpoints of the ith line are (i, 0) and
(i, height[i]).

Find two lines that together with the x-axis form a container that holds the
most water. Return the maximum amount of water a container can store.

Example:
Input:  height = [1,8,6,2,5,4,8,3,7]
Output: 49

Key Logic:
- Start with left = 0, right = n - 1
- Area = min(height[left], height[right]) * (right - left)
- Move the pointer at the shorter line inward
- Track the max area seen

Time Complexity: O(N)
*/

public class ContainerWithMostWater {
    public static void main(String[] args) {
        // TODO: implement
    }
}
