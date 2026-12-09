/*
Cheapest Flights Within K Stops

Difficulty: Medium
Pattern: Graphs
Track: Premium (Hello Interview)
Source: https://www.hellointerview.com/learn/code/graphs/cheapest-flights-k-stops

Problem: Find the cheapest directed route from src to dst using at most k intermediate vertices, or -1 if none exists.

Example:
flights [(0,1,2),(1,2,3),(0,2,8)], src=0,dst=2,k=1 -> 5

Key Logic:
- Use k+1 rounds of relaxation with a snapshot from the previous round.

Target Complexity: O((k+1)*(V+E)) time, O(V) extra space
*/

class CheapestFlightsWithinKStops {
    public static void main(String[] args) {
        // TODO: implement
    }
}
