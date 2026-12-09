/*
Network Delay Time

Difficulty: Medium
Pattern: Graphs
Track: Premium (Hello Interview)
Source: https://www.hellointerview.com/learn/code/graphs/network-delay-time

Problem: Given a directed graph with nonnegative edge travel times and a starting vertex, compute the time by which every vertex receives a signal, or -1 if any cannot be reached.

Example:
edges [(1,2,3),(2,3,4),(1,3,9)], n=3, start=1 -> 7

Key Logic:
- Run Dijkstra, discard stale heap entries, and take the maximum finite distance.

Target Complexity: O((V+E) log(V+E)) time, O(V+E) space
*/

class NetworkDelayTime {
    public static void main(String[] args) {
        // TODO: implement
    }
}
