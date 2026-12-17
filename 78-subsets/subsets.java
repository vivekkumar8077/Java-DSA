class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        solve(nums,0,ans,new ArrayList<>());
        return ans;
    }
    private void solve(int nums[], int indx, List<List<Integer>> ans, ArrayList<Integer> list){
        if(indx == nums.length){
            ans.add(list);
            return;
        }
        ArrayList<Integer> l1 = new ArrayList<>(list);
        l1.add(nums[indx]);
        solve(nums, indx+1, ans, l1);
        solve(nums, indx+1, ans, new ArrayList<>(list));
    }
}