class Solution {
    public int secondHighest(String s) {
        int N = s.length();

        int first = -1;
        int second = -1;

        for(int i = 0 ; i < N ; i++){
            char a = s.charAt(i);
            if(Character.isDigit(a)){
                int temp = Integer.parseInt(a+"");

                if(temp > first){
                    second = first;
                    first = temp;
                }else{
                    if(second < temp && temp != first){
                        second = temp;
                    }
                }
            }
        }

        return second;
    }
}