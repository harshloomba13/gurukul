/*
Count Vowels in Substrings

Difficulty: Medium
Pattern: Prefix Sum

Problem: You are given a string word of lowercase English letters and a
list of queries where each query is [left, right]. For each query, return how
many vowels appear in word[left..right] inclusive. Vowels are a, e, i, o, u.

Example:
Input:  word = "aie", queries = [[0,2],[1,1]]
Output: [3,1]
Explanation: "aie" has 3 vowels; substring [1..1] = "i" has 1.

Key Logic:
- Build prefix: prefix[i] = vowels in word[0..i)
- Answer query = prefix[right+1] - prefix[left]

Time Complexity: O(N + Q)
*/

public class CountVowelsInSubstrings {
    public static void main(String[] args) {
        // TODO: implement
    }
}
