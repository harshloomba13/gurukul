/*
Word Search

Difficulty: Medium
Pattern: Backtracking

Problem: Given an m x n grid of characters board and a string word,
return true if word exists in the grid. The word can be constructed from
letters of sequentially adjacent cells (4-directional). The same letter cell
may not be used more than once.

Example:
Input:  board = [["A","B","C","E"],["S","F","C","S"],["A","D","E","E"]], word = "ABCCED"
Output: true

Key Logic:
- Start DFS from each cell matching word[0]
- Mark visited, recurse on neighbors, unmark (backtrack)

Time Complexity: O(M * N * 4^L) where L = word length
*/

public class WordSearch {
    public static void main(String[] args) {
        // TODO: implement
    }
}
