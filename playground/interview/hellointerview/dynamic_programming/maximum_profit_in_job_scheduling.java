/*
Maximum Profit in Job Scheduling

Difficulty: Medium
Pattern: Dynamic Programming

Problem: We have n jobs where every job is scheduled to be done from
startTime[i] to endTime[i], obtaining profit of profit[i]. You are given
startTime, endTime and profit arrays. Return the maximum profit you can take
such that there are no two jobs in the subset with overlapping time ranges.
Jobs that end at time t and start at t do not conflict.

Example:
Input:  startTime = [1,2,3,3], endTime = [3,4,5,6], profit = [50,10,40,70]
Output: 120

Key Logic:
- Sort jobs by end time
- DP + binary search previous non-overlapping job
- dp[i] = max(skip i, take i + best before i)

Time Complexity: O(N log N)
*/

public class MaximumProfitInJobScheduling {
    public static void main(String[] args) {
        // TODO: implement
    }
}
