/*
Bus Routes

Difficulty: Hard
Pattern: Bfs

Problem: You are given an array routes representing bus routes where
routes[i] is a bus route that the ith bus repeats forever. You start at
source and want to go to target. You can travel between bus stops by buses
only. Return the least number of buses you must take to travel from source to
target. Return -1 if impossible.

Example:
Input:  routes = [[1,2,7],[3,6,7]], source = 1, target = 6
Output: 2
Explanation: Take bus 0 from 1 to 7, then bus 1 from 7 to 6.

Key Logic:
- BFS on buses (or stops), modeling "taking a bus" as a step
- Map stop -> list of buses; visit buses/stops carefully to avoid TLE

Time Complexity: O(total stops across routes)
*/

public class BusRoutes {
    public static void main(String[] args) {
        // TODO: implement
    }
}
