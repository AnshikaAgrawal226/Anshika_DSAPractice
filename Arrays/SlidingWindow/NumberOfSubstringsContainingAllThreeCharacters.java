package SlidingWindow;

import java.util.HashMap;

public class NumberOfSubstringsContainingAllThreeCharacters {
    public int numberOfSubstrings(String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        int count=0;
        int l =0;
        int r =0;
        while(r<s.length()){
            //set.add(s.charAt(r));
            if(map.containsKey(s.charAt(r))){
                map.put(s.charAt(r),map.get(s.charAt(r))+1);
            }
            else{
                map.put(s.charAt(r),1);
            }
            while(map.size()==3){
                count = count+(s.length()-r);
                //set.remove
                if(map.get(s.charAt(l))==1){
                    map.remove(s.charAt(l));
                }
                else{
                    map.put(s.charAt(l),map.get(s.charAt(l))-1);
                }
                
                l++;
            }
            r++;
        }
        return count;
    }
}
