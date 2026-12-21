class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        solve(0,nums,ans);
        return ans;
    }
    private void solve(int indx, int nums[], List<List<Integer>> ans){
        int n = nums.length;
        if(indx == n){
            List<Integer> temp = new ArrayList<>();
            for(int num : nums){
                temp.add(num);
            }
            ans.add(temp);
            return;
        }
        for(int i = indx; i < n; i++){
            swap(i,indx,nums);
            solve(indx+1,nums,ans);
            swap(i,indx,nums);
        }
    }
    private void swap(int i, int indx, int nums[]){
        int temp = nums[i];
        nums[i] = nums[indx];
        nums[indx] = temp;
    }
}