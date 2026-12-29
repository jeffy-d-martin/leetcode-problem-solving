class Solution {
    public int lengthOfLongestSubstring(String s) {
        int ans = 0;
        int [] freq = new int [256];
        int N = s.length();

        for(int left = 0 , right = 0 ; right < N ; right++){
            if(freq[s.charAt(right)] != 0){
                while(freq[s.charAt(right)] != 0){
                    freq[s.charAt(left++)]--;
                }
            }
            if(right - left + 1 > ans) ans = right - left + 1;
            freq[s.charAt(right)]++;
        }

        return ans;
    }
}