/*
Daily Temperatures

Difficulty: Medium
Pattern: Stack

Problem: Given an array of integers temperatures representing daily
temperatures, return an array answer such that answer[i] is the number of days
you have to wait after the ith day to get a warmer temperature. If there is no
future day, answer[i] = 0.

Example:
Input:  temperatures = [73,74,75,71,69,72,76,73]
Output: [1,1,4,2,1,1,0,0]

Key Logic (monotonic stack):
- Stack stores indices of decreasing temperatures
- When a warmer day appears, resolve previous colder days

Time Complexity: O(N)
*/

public class DailyTemperatures {
    public static void main(String[] args) {
        // TODO: implement
    }
}
