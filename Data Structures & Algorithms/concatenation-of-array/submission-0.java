class Solution {
    public int[] getConcatenation(int[] nums) {
        int n = nums.length;
        int[] ans = new int[2*n];
        for(int i=0;i<n;i++){
            ans[i] = nums[i];
           ans[n+i] = nums[i]; 
        }
        // for(int i=n+1;i<ans.length;i++){
        //     ans[i] = nums
        // }
        return ans;
    }
}