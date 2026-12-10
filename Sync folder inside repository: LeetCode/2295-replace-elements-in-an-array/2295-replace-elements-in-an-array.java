class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        int m = operations.length;
        // ArrayList<Integer>list = new ArrayList<>();
        // for(int i=0;i<n;i++){
        //     list.add(nums[i]);
        // }
        HashMap<Integer,Integer>map = new HashMap<>();
            for(int i=0;i<n;i++){
           map.put(nums[i],i);
        }
        int ans[] = nums.clone();
        for(int i=0;i<m;i++){
            if(map.containsKey(operations[i][0])){
                int index = map.get(operations[i][0]);
                ans[index] = operations[i][1];
               map.remove(operations[i][0]);
               map.put(operations[i][1],index);
            }
            
        }
        return ans;
    }
}