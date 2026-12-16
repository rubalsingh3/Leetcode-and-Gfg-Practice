class Solution {
    int[][][] dp;
    public int removeBoxes(int[] boxes) {
        int n = boxes.length;
        dp = new int[n][n][n];

        return solve(boxes, 0, n-1, 0);
    }
    public int solve(int[] boxes, int l, int r, int k){
        // no boxes remaining
        if(l > r) return 0;

        // already calculated
        if(dp[l][r][k] != 0) return dp[l][r][k];

        // choice 1 - remove current group now
        int c1 = (k + 1) * (k + 1) + solve(boxes, l+1, r, 0);

        // choice 2 - delay removal for merging later
        for(int m = l+1; m <= r; m++){
            if(boxes[m] == boxes[l]){
                int c2 = solve(boxes, l+1, m-1, 0) + solve(boxes, m, r, k+1);
                c1 = Math.max(c1, c2);
            }
        }

        return dp[l][r][k] = c1;
    }
}