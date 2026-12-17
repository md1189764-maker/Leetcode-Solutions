// class Solution {
//     public int trap(int[] height) {

//         int n = height.length;
//         int totalWater = 0;

//         for(int i = 0; i < n; i++){

//             // Step 3: Find leftMax
//             int leftMax = 0;

//             for(int j = 0; j < i; j++){
//                 if(height[j] > leftMax){
//                     leftMax = height[j];
//                 }
//             }

//             // Step 4: Find rightMax
//             int rightMax = 0;

//             for(int j = i + 1; j < n; j++){
//                 if(height[j] > rightMax){
//                     rightMax = height[j];
//                 }
//             }

//             // Step 5: Calculate trapped water
//             int water = Math.min(leftMax, rightMax) - height[i];

//             // Step 6: Add water
//             if(water > 0){
//                 totalWater += water;
//             }
//         }

//         return totalWater;
//     }
// }
class Solution {
    public int trap(int[] height) {

        int n = height.length;

        if(n == 0) return 0;

        int[] leftMax = new int[n];
        int[] rightMax = new int[n];

        int totalWater = 0;

        // Step 1: Calculate Prefix Maximum
        leftMax[0] = height[0];

        for(int i = 1; i < n; i++){
            leftMax[i] = Math.max(leftMax[i-1], height[i]);
        }

        // Step 2: Calculate Suffix Maximum
        rightMax[n-1] = height[n-1];

        for(int i = n-2; i >= 0; i--){
            rightMax[i] = Math.max(rightMax[i+1], height[i]);
        }

        // Step 3: Calculate trapped water
        for(int i = 0; i < n; i++){

            int water = Math.min(leftMax[i], rightMax[i]) - height[i];

            totalWater += water;
        }

        return totalWater;
    }
}