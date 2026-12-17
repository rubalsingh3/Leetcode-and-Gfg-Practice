class Solution {
    public int[] rearrangeArray(int[] nums) {
        int n = nums.length;

        ArrayList<Integer> positive = new ArrayList<>(n/2);
        ArrayList<Integer> negative = new ArrayList<>(n/2);

        int[] res = new int[n];

        for(int i = 0; i < n; i++){
            if(nums[i] >= 0) positive.add(nums[i]);
            else negative.add(nums[i]);
        }

        for(int i = 0; i < n; i++){
            if(i % 2 == 0){
                res[i] = positive.remove(0);
            }else{
                res[i] = negative.remove(0);
            }
        }

        return res;
    }
}