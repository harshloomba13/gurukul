/*
Largest Rectangle in Histogram

Difficulty: Hard
Pattern: Stack

Problem: Given an array of integers heights representing the histogram's
bar height where the width of each bar is 1, return the area of the largest
rectangle in the histogram.

Example:
Input:  heights = [2,1,5,6,2,3]
Output: 10

Key Logic (monotonic stack):
- Keep increasing bar indices on the stack
- When a shorter bar appears, pop and compute width using the new top as left bound

Time Complexity: O(N)
*/

public class LargestRectangleInHistogram {
    public static void main(String[] args) {
        // TODO: implement
    }
}
