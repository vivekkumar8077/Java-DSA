class Solution {
    public int kthGrammar(int n, int k) {
        if(k == 1){
            return 0;
        }
        int currCols = (int)Math.pow(2,n-1);
        int prevCols = currCols/2;
        if(k > prevCols){
            return 1 - kthGrammar(n-1, k-prevCols);
        }else{
            return kthGrammar(n-1, k);
        }
    }
}