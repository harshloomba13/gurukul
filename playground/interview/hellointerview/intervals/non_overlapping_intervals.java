/*
Non-Overlapping Intervals

Difficulty: Medium
Pattern: Intervals

Problem: Given an array of intervals intervals where
intervals[i] = [starti, endi], return the minimum number of intervals you need
to remove to make the rest of the intervals non-overlapping.

Example:
Input:  intervals = [[1,2],[2,3],[3,4],[1,3]]
Output: 1

Key Logic:
- Sort by end time
- Greedily keep intervals that start after the last kept end
- Count how many you skip

Time Complexity: O(N log N)
*/

public class NonOverlappingIntervals {
    public static void main(String[] args) {
        // TODO: implement
    }
}
