// class Solution {
//     public List<List<Integer>> subsetsWithDup(int[] nums) {
//         Arrays.sort(nums);
//         List<List<Integer>> ans= new ArrayList<>();
//         subset(ans,new ArrayList<>(),nums,0);
//         return ans;
//     }
//     public void subset(List<List<Integer>> ans ,List<Integer>ds ,int nums[],int start){
//         ans.add(new ArrayList<>(ds));
//         for(int i=start;i<nums.length;i++){
//             if(i>start && nums[i]==nums[i-1]){
//                 continue;
//             }
//             ds.add(nums[i]);
//             subset(ans,ds,nums,i+1);
//             ds.remove(ds.size()-1);
//         }
//     }
// }


// using bit manipulation

class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        
        List<List<Integer>> ans = new ArrayList<>();

        int n = nums.length;
        for(int i=0;i<(1<<n);i++){
            List<Integer>list = new ArrayList<>();
            for(int j=0;j<n;j++){
                if((i&(1<<j))!=0){
                    list.add(nums[j]);
                }
            }
        Collections.sort(list);
         if(!ans.contains(list))
            ans.add(list);   
        }
        return ans;
    }
}