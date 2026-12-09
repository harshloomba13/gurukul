/*
Longest Repeating Character Replacement

Difficulty: Medium
Pattern: Sliding Window

Problem: You are given a string s and an integer k. You can choose any
character of the string and change it to any other uppercase English character
at most k times. Return the length of the longest substring containing the
same letter after performing the above operations.

Example:
Input:  s = "AABABBA", k = 1
Output: 4

Key Logic:
- Window is valid if (window length - count of most frequent char) <= k
- Expand right; shrink left when too many replacements are needed
- Track max valid window length

Time Complexity: O(N)
*/

public class LongestRepeatingCharacterReplacement {
    public static void main(String[] args) {
        // TODO: implement
    }
}
