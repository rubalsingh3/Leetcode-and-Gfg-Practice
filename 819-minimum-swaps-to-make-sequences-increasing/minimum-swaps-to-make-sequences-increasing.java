class Solution {
    public int minSwap(int[] nums1, int[] nums2) {
        int keep = 0;
        int swap = 1;

        for(int i = 1; i < nums1.length; i++){
            int currKeep = Integer.MAX_VALUE;
            int currSwap = Integer.MAX_VALUE;

            // both array increasing normally
            if(nums1[i] > nums1[i-1] && nums2[i] > nums2[i-1]){
                currKeep = keep;            
                currSwap = swap + 1;    
            }
            // both array increasing when compared across arrays
            if(nums1[i] > nums2[i-1] && nums2[i] > nums1[i-1]){
                currKeep = Math.min(currKeep, swap);
                currSwap = Math.min(currSwap, keep + 1);
            }

            keep = currKeep;
            swap = currSwap;
        }

        return Math.min(keep, swap);
    }
}