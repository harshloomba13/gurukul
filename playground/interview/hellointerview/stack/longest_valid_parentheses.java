/*
Longest Valid Parentheses

Difficulty: Hard
Pattern: Stack

Problem: Given a string containing just '(' and ')', return the length of
the longest valid (well-formed) parentheses substring.

Example:
Input:  s = ")()())"
Output: 4
Explanation: "()()"

Key Logic:
- Stack of indices; seed with -1 as a base
- On '(', push index; on ')', pop then either update length or push new base

Time Complexity: O(N)
*/

public class LongestValidParentheses {
    public static void main(String[] args) {
        // TODO: implement
    }
}
