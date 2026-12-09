/*
Gas Station

Difficulty: Medium
Pattern: Greedy

Problem: There are n gas stations along a circular route. gas[i] is the
amount of gas at station i, cost[i] is the cost to travel from i to i+1.
Return the starting gas station's index if you can travel around the circuit
once in the clockwise direction, otherwise return -1. If a solution exists,
it is unique.

Example:
Input:  gas = [1,2,3,4,5], cost = [3,4,5,1,2]
Output: 3

Key Logic:
- If total gas < total cost, impossible
- Otherwise the unique start is after the lowest cumulative tank point

Time Complexity: O(N)
*/

public class GasStation {
    public static void main(String[] args) {
        // TODO: implement
    }
}
