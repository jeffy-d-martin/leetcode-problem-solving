class Solution {
    public int findCenter(int[][] edges) {
        int [] freq = new int[edges.length + 2];

        for(int [] i : edges){
            if(freq[i[0]] == 1) return i[0]; 
            if(freq[i[1]] == 1) return i[1]; 
            freq[i[0]]++;
            freq[i[1]]++;
        }

        return -1;
    }
}