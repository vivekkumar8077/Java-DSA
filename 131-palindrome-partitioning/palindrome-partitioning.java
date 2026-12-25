class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> ans = new ArrayList<>();
        solve(s,0,ans,new ArrayList<>());
        return ans;
    }
    private void solve(String s , int indx, List<List<String>> ans, ArrayList<String> tempans){
        if(indx == s.length()){
            ans.add(new ArrayList<>(tempans));
            return;
        }
        for(int i = indx; i < s.length(); i++){
            if(isPalindrome(s,indx,i)){
                tempans.add(s.substring(indx,i+1));
                solve(s,i+1,ans,tempans);
                tempans.remove(tempans.size()-1);
            }
        }
    }
    private boolean isPalindrome(String s, int left, int right){
        while(left < right){
            if(s.charAt(left) != s.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}