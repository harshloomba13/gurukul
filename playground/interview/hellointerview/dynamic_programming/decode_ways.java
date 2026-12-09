/*
Decode Ways

Difficulty: Medium
Pattern: Dynamic Programming

Problem: A message containing letters from A-Z can be encoded into
numbers using 'A' -> 1 ... 'Z' -> 26. Given a string s containing only digits,
return the number of ways to decode it. Leading zeros are invalid.

Example:
Input:  s = "226"
Output: 3
Explanation: "BZ" (2 26), "VF" (22 6), "BBF" (2 2 6)

Key Logic:
- dp[i] = ways to decode suffix/prefix ending at i
- Take 1 digit if valid; take 2 digits if 10..26

Time Complexity: O(N)
*/

public class DecodeWays {
    public static void main(String[] args) {
        // TODO: implement
    }
}
