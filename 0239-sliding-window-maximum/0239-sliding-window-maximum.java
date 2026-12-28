class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int [] answer = new int[nums.length - k + 1];

        int[] freq = new int[20_001];

        int index = 0;

        for(int left = 0 , right = 0 ; right < nums.length ; right++){
            freq[10000 + nums[right]]++;
            if(right - left + 1 == k){
                for(int i = 20000 ; i > -1 ; i--){
                    if(freq[i] > 0){
                        answer[index++] = i - 10000;
                        break;
                    }
                }
                freq[10000 + nums[left++]]--;
            }
        }

        return answer;

    }
}