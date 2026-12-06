class Solution {
    public int maxArea(int[] height) {

        int n = height.length;

        // Step 1: Initialize two pointers
        int i = 0;
        int j = n - 1;

        int maxArea = 0;

        // Step 2: Iterate using two pointers
        while (i < j) {

            // Step 3: Calculate width
            int width = j - i;

            // Step 4: Find minimum height
            int minHeight = Math.min(height[i], height[j]);

            // Step 5: Calculate current area
            int area = width * minHeight;

            // Step 6: Update maximum area
            if (area > maxArea) {
                maxArea = area;
            }

            // Step 7: Move the smaller-height pointer
            if (height[i] < height[j]) {
                i++;
            } else {
                j--;
            }
        }

        // Step 8: Return maximum area
        return maxArea;
    }
}