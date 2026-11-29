class Solution {
    public int findMirrorException(int[] nums) {
        HashSet<Integer>set = new HashSet<>();
        for(int ele : nums){
            set.add(ele);
        }
        int n = nums.length;
        for(int i=0;i<n;i++){
            int rev = 0;
            int temp = nums[i];
            while(temp>0){
                rev = rev*10+(temp%10);
                temp/=10;
            }
            if(!set.contains(rev)){
                return nums[i];
            }
        }
        return -1;
    }
}