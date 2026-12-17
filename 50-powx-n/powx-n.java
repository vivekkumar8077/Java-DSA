class Solution {
    public double myPow(double x, int n) {
        return solve(x,n);
    }
    private double solve(double x, int n){
        if(n == 0) return 1.0;
        if(n == Integer.MIN_VALUE){
            return (1/solve(x,Integer.MAX_VALUE))/x;
        }
        if(n < 0){
            return (1/solve(x,-n));
        }
        double half = solve(x,n/2);
        if(n % 2 == 0){
            return half * half;
        }
        return half * half * x;
    }
}