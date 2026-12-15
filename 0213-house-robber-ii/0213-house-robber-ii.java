class Solution {

    public int helper(int[] nums, int start, int end){

        int n= nums.length;
        int prev1 = nums[start];
        int prev2 = Math.max(nums[start],nums[start+1]);
        int result = prev2;

        for(int i = start+2; i<=end; i++){

            result = Math.max(prev1+nums[i], prev2);
            prev1 = prev2;
            prev2 = result;
        }

        return result;
    }

    public int rob(int[] nums) {
        
        int n = nums.length;
        if(n==1) return nums[0];
        if(n==2) return Math.max(nums[0], nums[1]);

        return Math.max(helper(nums, 0, n-2), helper(nums,1,n-1));
    }
}