class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> ans = new ArrayList<>();
        solve(n,n,ans,"");
        return ans;
    }
    private void solve(int open, int close, List<String> ans, String s){
        if(open == 0 && close == 0){
            ans.add(s);
            return;
        }
        if(open == close){
            solve(open-1,close,ans,s+"(");
        }else if(open == 0){
            solve(open,close-1,ans,s+")");
        }else{
            solve(open-1,close,ans,s+"(");
            solve(open,close-1,ans,s+")");
        }
    }
}