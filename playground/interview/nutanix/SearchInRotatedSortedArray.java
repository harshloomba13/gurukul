/*
Search in Rotated Sorted Array

Problem: There is an integer array nums sorted in ascending order (with distinct
values), then rotated at an unknown pivot. Given the array nums after rotation
and an integer target, return the index of target if it is in nums, or -1 if it
is not. The algorithm must run in O(log n) time.
*/

/*
Example:
Input:  nums = [4,5,6,7,0,1,2], target = 0
Output: 4

Originally [0,1,2,4,5,6,7], rotated at index 4 so 0 lands at index 4.
*/

public class SearchInRotatedSortedArray {
    public static void main(String[] args) {
        // TODO: implement search
        int[] nums = {4,5,6,7,0,1,2};
        int target = 0;
        System.out.println(search(nums, target));
    }

    public static int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        while(left <= right) {
            int mid = left + (right - left) / 2;
            if(nums[mid] == target) {
                return mid;
            } else if(nums[left] <= nums[mid] && nums[left] <= target && target < nums[mid]) {
                right = mid - 1;
            } else if(nums[left] <= nums[mid]) {
                left = mid + 1;
            } else if(nums[mid] < target && target <= nums[right]) {
                left = mid + 1;
            } else {
                right = mid - 1;
            } 
        }
        return -1;
    }
}