class Solution {
    public int countDistinctIntegers(int[] nums) {
        Set<Integer>set = new HashSet<>();
        int n = nums.length;
        for(int i=0;i<n;i++){
            set.add(nums[i]);
            int rev =0;
            while(nums[i]>0){
                rev = rev*10+(nums[i]%10);
                nums[i]/=10;
            }
            set.add(rev);
        }
        return set.size();
    }
}