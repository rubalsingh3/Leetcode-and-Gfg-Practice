class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        int sum = 0;
        int res = 0;

        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(0, 1);

        for(int num : nums){
            // find odd numbers
            if(num % 2 != 0) sum++;

            // find previous prefix sum
            res += map.getOrDefault(sum - k, 0);

            // store current prefix sum
            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }
        return res;
    }
}