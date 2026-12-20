class Solution {
    public long subArrayRanges(int[] nums) {
        return sumOfMaxSub(nums) - sumOfMinSub(nums);
    }
    private long sumOfMaxSub(int nums[]){
        int n = nums.length;
        Stack<Integer> stack = new Stack<>();
        long sum = 0;
        for(int i = 0; i <= n; i++){
            while(!stack.isEmpty() && (i==n || nums[stack.peek()] < nums[i])){
                int mid = stack.pop();
                int prev = stack.isEmpty() ? -1 : stack.peek();
                long left = mid - prev;
                long right = i - mid;
                sum += left * right * nums[mid];
            }
            stack.push(i);
        }
        return sum;
    }
    private long sumOfMinSub(int nums[]){
        int n = nums.length;
        Stack<Integer> stack = new Stack<>();
        long sum = 0;
        for(int i = 0; i <= n; i++){
            while(!stack.isEmpty() && (i==n || nums[stack.peek()] > nums[i])){
                int mid = stack.pop();
                int prev = stack.isEmpty() ? -1 : stack.peek();
                long left = mid - prev;
                long right = i - mid;
                sum += left * right * nums[mid];
            }
            stack.push(i);
        }
        return sum;
    }
}