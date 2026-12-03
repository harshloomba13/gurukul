/*
Find the Winner of the Circular Game (Josephus Problem)

Problem: There are n friends sitting in a circle numbered from 1 to n. Starting
from friend 1, count the next k friends (including yourself) and eliminate the
k-th friend. Continue from the next friend until only one remains. Return the
winner.

Example: n = 5, k = 2 -> Winner = 3

Approaches:
1. Simulation with Queue (easier to explain):
   - Put all friends 1 to n in a queue
   - While more than one remains: move first (k-1) friends to the back, then
     dequeue and eliminate the k-th
   - Time: O(N x K)

2. Recursive Formula (optimized):
   - f(n, k) = (f(n-1, k) + k) % n
   - Base case: f(1, k) = 0 (0-indexed)
   - Time: O(N)
*/

public class CircularGameWinner {
    public static void main(String[] args) {
        // TODO: implement findTheWinner
    }
}
