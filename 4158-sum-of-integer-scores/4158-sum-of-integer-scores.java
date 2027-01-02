class Solution {
    public int scoresSum(int[] nums) {
        int answer = 0;
        for(int i = 0 ; i < nums.length ; i++){
            int [] freq = new int [10];
            int num = nums[i];
            while(num > 0){
                freq[num % 10]++;
                num = num / 10;
            }
            for(int j = 0 ; j < 10 ; j++){
                if(freq[j] > 1){
                    answer += j * freq[j];
                }
            }
        }

        return answer;
    }
}