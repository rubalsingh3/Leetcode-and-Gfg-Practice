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

        int pos = 0;
        int neg = 0;

        for(int i = 0; i < n; i++){
            if(i % 2 == 0){
                res[i] = positive.get(pos++);
            }else{
                res[i] = negative.get(neg++);
            }
        }

        return res;
    }
}