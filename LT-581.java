/*
Problem: 581. Shortest Unsorted Continuous Subarray
Link: https://leetcode.com/problems/shortest-unsorted-continuous-subarray/

Approach:
1. Initialize start = -1 and end = -2.
   - These default values ensure that an already sorted array returns 0.

2. Find the right boundary:
   - Traverse the array from left to right.
   - Maintain the maximum element seen so far.
   - If nums[i] < max, it means the current element is out of order.
   - Update end = i.

3. Find the left boundary:
   - Traverse the array from right to left.
   - Maintain the minimum element seen so far.
   - If nums[i] > min, it means the current element is out of order.
   - Update start = i.

4. Calculate the length of the unsorted subarray:
   - Return end - start + 1.
   - If the array is already sorted, end - start + 1 returns 0.

Time Complexity: O(N)
Space Complexity: O(1)
*/

class Solution {
    public int findUnsortedSubarray(int[] nums) {
        int n = nums.length;

        // Default values handle an already sorted array
        int start = -1;
        int end = -2;

        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;

        // Find the right boundary
        for (int i = 0; i < n; i++) {

            max = Math.max(nums[i], max);

            if (nums[i] < max) {
                end = i;
            }
        }

        // Find the left boundary
        for (int i = n - 1; i >= 0; i--) {

            min = Math.min(min, nums[i]);

            if (nums[i] > min) {
                start = i;
            }
        }

        // Length of the shortest unsorted subarray
        return end - start + 1;
    }
}
