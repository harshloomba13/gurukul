/*
Find City with Fewest Reachable

Difficulty: Medium
Pattern: Graphs
Track: Premium (Hello Interview)
Source: https://www.hellointerview.com/learn/code/graphs/find-city-fewest-reachable

Problem: In an undirected weighted graph, choose the vertex that can reach the fewest other vertices within a distance threshold; break ties by largest vertex ID.

Example:
edges [(0,1,2),(1,2,2)], n=3, threshold=2 -> 2

Key Logic:
- Compute all-pairs distances with Floyd-Warshall, then count reachable neighbors.

Target Complexity: O(V^3) time, O(V^2) space
*/

class FindCityWithFewestReachable {
    public static void main(String[] args) {
        // TODO: implement
    }
}
