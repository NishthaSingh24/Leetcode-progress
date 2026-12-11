class Solution {
    public String reverseWords(String s) {
        int l = 0;
        int r = s.length() - 1;

//trim spaces from start and end
        while(l< s.length()){
            if(s.charAt(l)==' '){
                l = l + 1;
            }else{
                break;
            }
        }
        while(r >= 0){
            if(s.charAt(r)==' '){
                r = r - 1;
            }else{
                break;
            }
        }

//create a string builder 
        StringBuilder sB = new StringBuilder();

        while(l <= r){
            if(s.charAt(l) != ' '){
                sB.append(s.charAt(l));
                l = l + 1;
            } else if(s.charAt(l) == ' '){
                if(sB.charAt(sB.length() - 1) != ' '){
                    sB.append(' ');
                    l = l + 1;
                }else{
                    l = l + 1;
                }
            }
        }
//reverse the string inside set builder
        int i = 0;
        int j = sB.length() - 1;

        while( i < j){
            char temp = sB.charAt(i);
            sB.setCharAt(i , sB.charAt(j));
            sB.setCharAt(j, temp);

            i = i + 1;
            j = j - 1; 
        }

//word by word reverse
        int start = 0;
        int end = 0;

        while(start < sB.length()){
            while(end < sB.length() && sB.charAt(end) != ' '){
                end = end + 1;
            }

            int p1 = start;
            int p2 = end - 1;

            while(p1 < p2){
                char temp = sB.charAt(p1);
                sB.setCharAt(p1, sB.charAt(p2));
                sB.setCharAt(p2, temp);

                p1 = p1 + 1;
                p2 = p2 - 1;
            }

            start = end + 1;
            end = start;
        }

        return sB.toString();
    }
}