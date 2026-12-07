/*
Alien Dictionary

Problem: There is a new alien language that uses the English alphabet. However,
the order among the letters is unknown to you.

You are given a list of words from the alien language's dictionary, sorted
lexicographically by the rules of this new language.

Return the unique order of letters in this alien language in the smallest usual
lexicographical order. If there are multiple valid orders, return the smallest
in normal lexicographical order. If the order is invalid, return an empty string.

Example:
words = ["wrt","wrf","er","ett","rftt"]
correct alien order: "wertf"

Compare consecutive words to derive precedence:
- wrt vs wrf -> t before f
- wrf vs er -> w before e
- er vs ett -> r before t
- ett vs rftt -> e before r
*/

/*
Kahn's algorithm on this example:
1) Build edges from consecutive word mismatches: t->f, w->e, r->t, e->r.
 t->f, w->e, r->t, e->r. -> how we would be building the graph
2) In-degrees: w=0, e=1, r=1, t=1, f=1.
3) Queue starts with w (in-degree 0).
4) Pop w, reduce e to 0, enqueue e.
5) Pop e, reduce r to 0, enqueue r.
6) Pop r, reduce t to 0, enqueue t.
7) Pop t, reduce f to 0, enqueue f.
8) Pop f. Final order: w e r t f = "wertf".
*/

public class AlienDictionary {
    public static void main(String[] args) {
        // TODO: implement alienOrder
    }
}
