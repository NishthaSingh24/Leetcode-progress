class Solution {
    public String reverseVowels(String s) {
        int i = 0;
        int j = s.length() - 1;
        char[] arr = s.toCharArray();

        while(i < j){
            if ("aeiou".indexOf(Character.toLowerCase(s.charAt(i))) == -1){
                i = i + 1;
            }else if("aeiou".indexOf(Character.toLowerCase(s.charAt(j))) == -1 ){
                j = j - 1;
            }else{
                char temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;

                i = i + 1;
                j = j - 1;
            }
        }
        return new String(arr);
    }
}