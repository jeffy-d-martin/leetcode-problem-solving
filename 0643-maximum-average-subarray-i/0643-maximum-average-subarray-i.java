class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int N = nums.length;
        double answer = Integer.MIN_VALUE;

        double temp = 0;
        for(int left = 0 , right = 0 ; right < N ; right++){
            temp += nums[right]; 
            if(right - left + 1 == k){
                answer = Math.max(answer , (double)temp / k);
                temp -= nums[left++];
            }
        }

        return answer;
    }
}