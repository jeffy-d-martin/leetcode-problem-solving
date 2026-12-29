class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int ans = Integer.MAX_VALUE;

        int N = nums.length;

        int sum = 0;
        for(int left = 0 , right = 0 ; right < N ; right ++){
            sum += nums[right];
            if(sum >= target){
                
                while(sum >= target){
                    sum -= nums[left++];
                }

                if(ans > right - left + 1) ans = right - left + 2;
            }
        }
        return ans == Integer.MAX_VALUE ? 0 : ans;
    }
}