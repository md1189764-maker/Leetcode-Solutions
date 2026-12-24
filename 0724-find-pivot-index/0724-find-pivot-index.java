class Solution {
    public int pivotIndex(int[] nums) {
    int n = nums.length;
    int[]prefi = new int[n+1];
    prefi[0] = 0;
    for(int i =1;i<=n;i++){
     prefi[i] = prefi[i-1] + nums[i-1];
    }
    int []suff = new int[n+1];
    suff[n] = 0; 
    for(int i = n-1;i>=0;i--){
        suff[i]= suff[i+1] + nums[i];
    }
    for(int i = 0; i < n; i++){
        if(prefi[i] == suff[i+1]){
            return i;
        }
    }
    return -1;

        
    }
}