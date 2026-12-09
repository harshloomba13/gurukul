/*
Triangle Numbers

Difficulty: Medium
Pattern: Two Pointers

Problem: Given an integer array nums, return the number of triplets chosen
from the array that can make triangles if we take them as side lengths of a
triangle.

Example:
Input:  nums = [2,2,3,4]
Output: 3
Explanation: Valid triplets are (2,3,4), (2,3,4), (2,2,3).

Key Logic:
- Sort ascending
- For each rightmost side, two-pointer count pairs that satisfy a + b > c
- Move pointers based on the triangle inequality

Time Complexity: O(N^2)
*/

public class TriangleNumbers {
    public static void main(String[] args) {
        // TODO: implement
    }
}
