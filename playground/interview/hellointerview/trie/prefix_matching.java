/*
Prefix Matching

Difficulty: Medium
Pattern: Trie

Problem: Design a structure that, given a dictionary of words, can
efficiently answer: return all words that start with a given prefix (or the
longest matching dictionary word for a query, depending on the variant you
practice). Build it with a trie.

Example:
Dictionary: ["apple", "app", "apply", "banana"]
Prefix "app" -> ["app", "apple", "apply"]

Key Logic:
- Insert all words into a trie
- Walk the prefix, then DFS/BFS collect words from that node

Time Complexity: build O(total chars); query O(prefix + output)
*/

public class PrefixMatching {
    public static void main(String[] args) {
        // TODO: implement
    }
}
