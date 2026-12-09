/*
Apple Harvest (Koko Eating Bananas)

Difficulty: Medium
Pattern: Binary Search

Problem: Koko loves to eat bananas. There are n piles of bananas; the ith
pile has piles[i] bananas. Guarding returns in h hours. Koko can decide her
bananas-per-hour eating speed k. Each hour she chooses a pile and eats k
bananas from it (or all remaining if fewer than k). Return the minimum integer
k such that she can eat all bananas within h hours.

Example:
Input:  piles = [3,6,7,11], h = 8
Output: 4

Key Logic:
- Binary search on eating speed k between 1 and max(piles)
- Feasibility: hours needed with speed mid <= h

Time Complexity: O(N log M) where M = max pile
*/

public class AppleHarvest {
    public static void main(String[] args) {
        // TODO: implement
    }
}
