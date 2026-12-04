class Solution {
    int n;
    public int minFallingPathSum(int[][] matrix) {
        n = matrix.length;

        int[][] dp = new int[n][n];
        for(int[] row : dp) Arrays.fill(row, Integer.MAX_VALUE);

        int res = Integer.MAX_VALUE;

        for(int i = 0; i < n; i++){
            res = Math.min(res, solve(matrix, 0, i, dp));
        }

        return res;
    }
    public int solve(int[][] matrix, int row, int col, int[][] dp){
        if(col < 0 || col >= n) return Integer.MAX_VALUE;
        if(row == n-1) return matrix[row][col];

        if(dp[row][col] != Integer.MAX_VALUE) return dp[row][col];

        int left = solve(matrix, row + 1, col - 1, dp);
        int below = solve(matrix, row + 1, col, dp);
        int right = solve(matrix, row + 1, col + 1, dp);

        return dp[row][col] = matrix[row][col] + Math.min(left, Math.min(below, right));
    }
}