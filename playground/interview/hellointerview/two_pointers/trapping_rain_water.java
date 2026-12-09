/*
Trapping Rain Water

Difficulty: Hard
Pattern: Two Pointers

Problem: Given n non-negative integers representing an elevation map where
the width of each bar is 1, compute how much water it can trap after raining.

Example:
Input:  height = [0,1,0,2,1,0,1,3,2,1,2,1]
Output: 6

Key Logic:
- Two pointers with left_max and right_max
- Water at a bar = min(left_max, right_max) - height[i]
- Always advance the side with the smaller max

Time Complexity: O(N)
*/

public class TrappingRainWater {
    public static void main(String[] args) {
        // TODO: implement
    }
}
