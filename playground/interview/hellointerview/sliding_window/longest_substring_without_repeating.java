/*
Longest Substring Without Repeating Characters

Difficulty: Medium
Pattern: Sliding Window

Problem: Given a string s, find the length of the longest substring without
repeating characters.

Example:
Input:  s = "abcabcbb"
Output: 3
Explanation: "abc" is the longest substring with unique characters.

Key Logic:
- Expand right; track last seen index of each character
- When a duplicate appears inside the window, move left past it
- Track max window length

Time Complexity: O(N)
*/

public class LongestSubstringWithoutRepeating {
    public static void main(String[] args) {
        // TODO: implement
    }
}
