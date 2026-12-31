class Solution {
    public int maximum69Number (int num) {
        String s = String.valueOf(num);
        int arr[] = new int[s.length()];
        int count = 0;
        for(int i = 0; i < arr.length; i++){
            if(count < 1 && s.charAt(i) == '6'){
                arr[i] = 9;
                count++;
            }else{
                arr[i] = s.charAt(i)-'0';
            }
        }
        int ans = 0;
        for(int x : arr){
            ans = ans * 10 + x;
        }
        return ans;
    }
}