/*
Problem: Aggressive Cows
Platform: (Common DSA / Coding Platforms)
Approach: Binary Search on Answer + Greedy

Idea:
- We need to maximize the minimum distance between any two cows.
- Instead of searching positions, we binary search the distance.
- For each distance, we check if it is possible to place all cows.

Steps:
1. Sort the stalls.
2. Binary search on distance (low = 1, high = max - min).
3. For each mid distance, check feasibility using greedy placement.

Time Complexity: O(N log(max - min))
Space Complexity: O(1)
*/

import java.util.Arrays;

class Solution {

    public int aggressiveCows(int[] stalls, int k) {

        // Step 1: Sort stall positions
        Arrays.sort(stalls);

        int start = 1; // minimum possible distance
        int end = stalls[stalls.length - 1] - stalls[0]; // maximum possible distance

        int ans = -1;

        // Step 2: Binary Search on Answer (distance)
        while (start <= end) {

            int mid = start + (end - start) / 2;

            // Check if we can place cows with at least 'mid' distance
            if (canPlaceCows(stalls, k, mid)) {
                ans = mid;          // valid answer
                start = mid + 1;   // try for larger distance
            } else {
                end = mid - 1;     // reduce distance
            }
        }

        return ans;
    }

    // Helper function to check feasibility
    public boolean canPlaceCows(int[] stalls, int k, int minDistance) {

        int cowsPlaced = 1;              // place first cow at first stall
        int lastPosition = stalls[0];

        for (int i = 1; i < stalls.length; i++) {

            // If current stall is far enough, place next cow
            if (stalls[i] - lastPosition >= minDistance) {
                cowsPlaced++;
                lastPosition = stalls[i];
            }
        }

        return cowsPlaced >= k;
    }
}
