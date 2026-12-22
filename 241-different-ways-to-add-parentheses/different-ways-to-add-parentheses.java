class Solution {
    public List<Integer> diffWaysToCompute(String expression) {
        List<Integer> ans = new ArrayList<>();
        solve(expression, ans);
        return ans;
    }

    private void solve(String expression, List<Integer> ans){
        for(int i = 0; i < expression.length(); i++){
            char c = expression.charAt(i);
            if(c == '+' || c == '-' || c == '*'){
                List<Integer> leftHalf = new ArrayList<>();
                List<Integer> rightHalf = new ArrayList<>();
                solve(expression.substring(0,i),leftHalf);
                solve(expression.substring(i+1),rightHalf);
                for(int a : leftHalf){
                    for(int b : rightHalf){
                        if(c == '+'){
                            ans.add(a+b);
                        }else if(c == '-'){
                            ans.add(a-b);
                        }else{
                            ans.add(a*b);
                        }
                    }
                }
            }
        }
        if(ans.isEmpty()){
            ans.add(Integer.parseInt(expression));
            return;
        }
    }
}