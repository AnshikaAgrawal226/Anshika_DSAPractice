package SlidingWindow;

import java.util.ArrayList;

public class LongestSubstringWithoutRepeatingCharacters {
    public int lengthOfLongestSubstring(String s) {

        //Sliding Window Approach
        ArrayList<Character> list = new ArrayList<>();
        int length =0;
        int maxlen= 0;
        //int l =0;
        int r= 0;
        while(r<s.length()){
            while(list.contains(s.charAt(r))){
                maxlen = Math.max(maxlen,length);
                length--;
                list.remove(0);
            }
            if(!list.contains(s.charAt(r))){
                list.add(s.charAt(r));
                length++;
            }
            r++;
        }
        maxlen = Math.max(maxlen,length);
        return maxlen;

        //String Approach
        /* 
        String str = "";
        int end =0;
        int maxlength  =0;
        while(end<s.length()){
            while(str.contains(String.valueOf(s.charAt(end)))){
                maxlength = Math.max(maxlength,str.length());
                str = str.substring(1);

            }
            str = str+(s.charAt(end));
            
            end++;
        }
        maxlength = Math.max(maxlength,str.length());
        return maxlength;
        */
    }
}
