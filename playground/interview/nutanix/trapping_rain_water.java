/*
Trapping Rain Water

Problem: Given n non-negative integers representing an elevation map where the
width of each bar is 1, compute how much water it can trap after raining.

Example:
Input:  height = [0,1,0,2,1,0,1,3,2,1,2,1]
Output: 6

Diagram. # is a bar, ~ is trapped water. Each column is one index.
The number under the column is that bar's height.

3 |              #
2 |      # ~ ~ ~ # # ~ #
1 |  # ~ # # ~ # # # # # # #
    0 1 0 2 1 0 1 3 2 1 2 1

Water sits at min(tallest bar to the left, tallest bar to the right),
and only above the bar itself.

Index 2 holds 1. Left peak is 1, right peak is 3, so the waterline is 1
and the bar is 0.
Index 4 holds 1. Left peak is 2, right peak is 3, waterline 2, bar is 1.
Index 5 holds 2. Same waterline 2, bar is 0.
Index 6 holds 1. Same waterline 2, bar is 1.
Index 9 holds 1. Left peak is 3, right peak is 2, waterline 2, bar is 1.
Every other index holds 0: an edge, or the bar is already at the waterline.
1 + 1 + 2 + 1 + 1 = 6.
*/

public class TrappingRainWater {
    public static void main(String[] args) {
        int[] height = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};
        System.out.println(trap(height));
    }

    public static int trap(int[] height) {
        int total = 0;
        for (int i = 0; i < height.length; i++) {
            int leftMax = 0;
            for (int j = 0; j < i; j++) {
                if (height[j] > leftMax) {
                    leftMax = height[j];
                }
            }
            int rightMax = 0;
            for (int j = i + 1; j < height.length; j++) {
                if (height[j] > rightMax) {
                    rightMax = height[j];
                }
            }
            total += Math.max(0, Math.min(leftMax, rightMax) - height[i]);
        }
        return total;
    }
}
