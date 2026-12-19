class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int wordsIndx = 0;
        int left = 0;
        while(left < s.length() && wordsIndx < words.length){
            String str = words[wordsIndx];
            int indx = str.length();
            for(int j = 0; j < indx; j++){
                if(left >= s.length() || s.charAt(left) != str.charAt(j)){
                    return false;
                }
                left++;
            }
            wordsIndx++;
        }
        return left == s.length();
    }
}