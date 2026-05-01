/*
Problem: Single Element in Sorted Array
Platform: LeetCode
Approach: Binary Search

Idea:
- In a sorted array, every element appears twice except one.
- We use binary search to find the single element.
- We check neighbors and use index parity (even/odd) to decide direction.

Time Complexity: O(log n)
Space Complexity: O(1)
*/

class Solution {
    public int singleNonDuplicate(int[] nums) {

        int start = 0;
        int end = nums.length - 1;

        // Edge case: only one element
        if(nums.length == 1) return nums[0];

        while(start <= end){

            int mid = start + (end - start) / 2;

            // Check if mid is at start
            if(mid == 0){
                if(nums[mid] != nums[mid + 1]) return nums[mid];
            }

            // Check if mid is at end
            if(mid == nums.length - 1){
                if(nums[mid] != nums[mid - 1]) return nums[mid];
            }

            // Check if mid is the single element
            if(mid > 0 && mid < nums.length - 1 &&
               nums[mid] != nums[mid - 1] &&
               nums[mid] != nums[mid + 1]){
                return nums[mid];
            }

            // Use index parity to decide search direction
            if(mid % 2 == 0){
                // Even index
                if(mid > 0 && nums[mid] == nums[mid - 1]){
                    // Pair is broken → go left
                    end = mid - 1;
                }else{
                    // Pair is correct → go right
                    start = mid + 1;
                }
            }else{
                // Odd index
                if(mid > 0 && nums[mid] == nums[mid - 1]){
                    // Pair is correct → go right
                    start = mid + 1;
                }else{
                    // Pair is broken → go left
                    end = mid - 1;
                }
            }
        }

        return -1; // Should never reach here
    }
}
