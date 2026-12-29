class Solution {
    public int lengthOfLongestSubstring(String s) {
        int answer = 0;

        for(int left = 0 , right = 0 ; right < s.length() ; right++){
            
            if(!isValid(left , right , s)){
                left++;
            }

            int len = right - left + 1;

            if(len > answer) answer = len;
        }

        return answer;
    }

    private boolean isValid(int left , int right , String s){
        int [] freq = new int [256];


        for(int i = left ; i <= right ; i++){
            if(freq[s.charAt(i)] == 1) return false;
            freq[s.charAt(i)]++; 
        }

        return true;
    }
}