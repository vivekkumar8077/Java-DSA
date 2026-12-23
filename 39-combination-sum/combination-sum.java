class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> result = new ArrayList<>();
        solve(candidates,0,target,result,new ArrayList<>());
        return result;
    }
    private void solve(int candidates[],int indx, int target, List<List<Integer>> result, ArrayList<Integer> tempRes){
        if(target == 0){
            result.add(new ArrayList<>(tempRes));
            return;
        }
        for(int i = indx; i < candidates.length; i++){
            if(candidates[i] > target){
                break;
            }
            tempRes.add(candidates[i]);
            solve(candidates,i,target-candidates[i],result,tempRes);
            tempRes.remove(tempRes.size()-1);
        }
    }
}