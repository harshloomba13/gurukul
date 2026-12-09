/*
Decode String

Difficulty: Medium
Pattern: Stack

Problem: Given an encoded string, return its decoded string. The encoding
rule is: k[encoded_string], where the encoded_string inside the brackets is
repeated exactly k times. k is guaranteed to be a positive integer.

Example:
Input:  s = "3[a2[c]]"
Output: "accaccacc"

Key Logic:
- Use stacks for counts and partial strings
- On ']', pop and repeat the current string count times, then append to previous

Time Complexity: O(N * max_repeat) bounded by output size
*/

public class DecodeString {
    public static void main(String[] args) {
        // TODO: implement
    }
}
