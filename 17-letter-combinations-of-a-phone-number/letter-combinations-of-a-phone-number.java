class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> ans = new ArrayList<>();
        String map[] = {"", "", "abc", "def", "ghi","jkl", "mno", "pqrs", "tuv", "wxyz"};
        solve(digits, 0, ans, map, new StringBuilder());
        return ans;
    }
    private void solve(String digits, int indx, List<String> ans, String map[],StringBuilder sb){
        if(indx >= digits.length()){
            ans.add(sb.toString());
            return;
        }
        int value = digits.charAt(indx)-'0';
        String s = map[value];
        for(char c : s.toCharArray()){
            sb.append(c);
            solve(digits,indx+1,ans,map,sb);
            sb.deleteCharAt(sb.length()-1);
        }
    }
}