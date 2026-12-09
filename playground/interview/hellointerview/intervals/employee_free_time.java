/*
Employee Free Time

Difficulty: Hard
Pattern: Intervals

Problem: We are given a list schedule of employees' working times. Each
employee has a list of non-overlapping intervals sorted by start time.
Return the list of finite common free intervals across all employees,
also sorted by start time.

Example:
Input:  schedule = [[[1,2],[5,6]],[[1,3]],[[4,10]]]
Output: [[3,4]]

Key Logic:
- Flatten all intervals and sort by start
- Merge busy intervals across everyone
- Gaps between merged busy blocks are common free time

Time Complexity: O(N log N) where N is total intervals
*/

public class EmployeeFreeTime {
    public static void main(String[] args) {
        // TODO: implement
    }
}
