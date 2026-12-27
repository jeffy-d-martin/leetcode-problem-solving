class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int [] freq = new int[26];

        int [] temp = new int[26];

        for(int i = 0 ; i < s1.length() ; i++) freq[s1.charAt(i) - 97]++;

        for(int left = 0 , right = 0 ; right < s2.length() ; right++){
            temp[s2.charAt(right) - 'a']++;
            if(right - left + 1 == s1.length()){
                if(Arrays.equals(freq , temp)) return true;
                temp[s2.charAt(left++) - 'a']--;
            }
        }
        return false;
    }
}