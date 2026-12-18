class Solution {
    public long maxAlternatingSum(int[] nums) {
        long odd = 0;
        long even = 0;

        for(int x : nums){
            long temp1 = Math.max(odd, even + x);
            long temp2 = Math.max(even, odd - x);

            odd = temp1;
            even = temp2;
        }

        return Math.max(odd, even);
    }
}