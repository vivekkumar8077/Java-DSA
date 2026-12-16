class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Deque<Integer> dq = new ArrayDeque<>();
        int ans[] = new int[nums.length-k+1];
        int left = 0, right = 0, indx = 0;
        while(right < nums.length){
            while(!dq.isEmpty() && dq.peekLast() < nums[right]){
                dq.pollLast();
            }
            dq.addLast(nums[right]);
            
            if(right - left + 1 == k){
                ans[indx] = dq.peekFirst();
                indx++;
                if(dq.peekFirst() == nums[left]){
                    dq.pollFirst();
                }
                left++;
            }
            right++;
        }
        return ans;
    }
}