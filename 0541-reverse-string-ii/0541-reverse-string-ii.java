class Solution {
    public void reverseString(int i, int j, char[] str){

        while(i<j){
            char temp = str[i];
            str[i] = str[j];
            str[j] = temp;

            i = i + 1;
            j = j - 1;
        }
    }
    public String reverseStr(String s, int k) {
        char [] str = s.toCharArray();
        int n = str.length;

        for(int i = 0; i <= n-1; i += 2*k){
            if(i+k-1 <= n-1){
                reverseString(i , i+k-1, str);
            }else{
                reverseString(i , n-1, str);
            }
        }

        String ans = new String(str);
        return ans;
    }
}