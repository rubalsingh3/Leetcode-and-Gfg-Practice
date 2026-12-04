class Solution {
    public int tallestBillboard(int[] rods) {
        // we are using 10001 because the total difference can be -5000 <= diff <= 5000
        // so adding 5000 to the dp during calculation nullifies the negative value 
        
        int[][] dp = new int[21][10001];
        for(int[] row : dp) Arrays.fill(row, -1);

        return solve(rods, 0, 0, dp) / 2;
    }
    public int solve(int[] rods, int i, int diff, int[][] dp){
        if(i >= rods.length){
            if(diff == 0) return 0;
            return Integer.MIN_VALUE;
        }

        if(dp[i][diff + 5000] != -1) return dp[i][diff + 5000];

        int left = rods[i] + solve(rods, i + 1, diff + rods[i], dp); 
        int right = rods[i] + solve(rods, i + 1, diff - rods[i], dp);
        int skip = solve(rods, i + 1, diff, dp);

        return dp[i][diff + 5000] =  Math.max(skip, Math.max(left, right));
    }
}