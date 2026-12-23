class Solution {
    public boolean validPartition(int[] nums) {
        int n = nums.length;

        boolean[] dp = new boolean[n+1];

        dp[0] = true;

        for(int i = 2; i <= n; i++){
            // case 1: last 2 elements are equal
            if(nums[i-1] == nums[i-2]){
                dp[i] = dp[i] || dp[i-2];
            }

            // case 2: last 3 elements are equal
            if(i >= 3 && nums[i-1] == nums[i-2] && nums[i-2] == nums[i-3]){
                dp[i] = dp[i] || dp[i-3];
            }

            // case 3: last 3 elements are increasing
            if(i >= 3 && 
                (nums[i-3] + 1 == nums[i-2]) && 
                (nums[i-2] + 1 == nums[i-1])){
                    dp[i] = dp[i] || dp[i-3];
                }
        }

        return dp[n];
    }
}