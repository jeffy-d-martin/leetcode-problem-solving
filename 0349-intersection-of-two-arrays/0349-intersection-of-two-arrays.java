class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        int[] freq = new int[1001];

        for(int i = 0 ; i < nums1.length ; i++){
            freq[nums1[i]] = 1;
        }

        int count = 0;

        for(int i = 0 ; i < nums2.length ; i++){
            if(freq[nums2[i]] == 1){
                freq[nums2[i]] = 2;
                count++;
            }
        }

        int [] answer = new int[count];
        int index = 0;
        for(int i = 0 ; i <= 1000 ; i++){
            if(freq[i] == 2){
                answer[index++] = i;
            }
        }

        return answer;
    }
}