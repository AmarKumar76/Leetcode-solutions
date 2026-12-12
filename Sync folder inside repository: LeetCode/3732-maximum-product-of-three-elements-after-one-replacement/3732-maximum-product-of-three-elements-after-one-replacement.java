class Solution {
    public long maxProduct(int[] nums) {
         Arrays.sort(nums);
        int n = nums.length;
        long pairMax = Math.max(
                1L * nums[0] * nums[1],          
                1L * nums[n - 1] * nums[n - 2]   
        );
        long pairMin = 1L * nums[0] * nums[n - 1]; 
        long ans1 = 100000L * pairMax;
        long ans2 = -100000L * pairMin;
        return Math.max(ans1, ans2);
    }
}