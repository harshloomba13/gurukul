/*
Move Zeroes

Difficulty: Easy
Pattern: Two Pointers

Problem: Given an integer array nums, move all 0's to the end of it while
maintaining the relative order of the non-zero elements. Do this in-place
without making a copy of the array.

Example:
Input:  nums = [0,1,0,3,12]
Output: [1,3,12,0,0]

Key Logic:
- Keep a write pointer for the next non-zero slot
- Scan left to right; when you see a non-zero, swap/write it forward
- Remaining slots become zeros

Time Complexity: O(N)
*/

public class MoveZeroes {
    public static void main(String[] args) {
        // TODO: implement
    }
}
