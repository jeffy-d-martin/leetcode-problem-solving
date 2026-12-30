class Solution {
    public String kthDistinct(String[] arr, int k) {
        for(int i = 0 ; i < arr.length ; i++){
            boolean isR = false;
            for(int j = i + 1 ; j < arr.length ; j++){
                if(arr[i].equals("0"))break;
                if(arr[i].equals(arr[j])){
                    arr[j] = "0";
                    isR = true;
                }
            }
            if(isR) arr[i] = "0";
        }
        int count = 0;
        for(int i = 0 ; i < arr.length ; i++){
            if(arr[i] != "0"){
                count++;
            }

            if(count == k) return arr[i];
        }

        return "";
    }
}