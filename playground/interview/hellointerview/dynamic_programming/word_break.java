/*
Word Break

Difficulty: Medium
Pattern: Dynamic Programming

Problem: Given a string s and a dictionary of strings wordDict, return
true if s can be segmented into a space-separated sequence of one or more
dictionary words. The same word may be reused multiple times.

Example:
Input:  s = "leetcode", wordDict = ["leet","code"]
Output: true

Key Logic:
- dp[i] = true if s[0..i) can be segmented
- For each end i, try dictionary words ending at i

Time Complexity: O(N^2 * W) depending on dictionary checks
*/

public class WordBreak {
    public static void main(String[] args) {
        // TODO: implement
    }
}
