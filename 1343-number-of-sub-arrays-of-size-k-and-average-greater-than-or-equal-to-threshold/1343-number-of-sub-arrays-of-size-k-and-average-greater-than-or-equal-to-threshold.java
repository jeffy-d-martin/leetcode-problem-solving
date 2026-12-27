class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int count = 0;
        int total = 0;
        for(int left = 0 , right = 0 ; right < arr.length ; right++){

            total += arr[right];

            if(right - left + 1 == k){
                if(threshold <= total / k)count++;
                total -= arr[left++];
            }
            
        }

        return count;
    }
}