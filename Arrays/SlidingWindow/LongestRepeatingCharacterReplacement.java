package SlidingWindow;
import java.util.HashMap;

public class LongestRepeatingCharacterReplacement {
    public int characterReplacement(String s, int k) {
        //Most optimal approach
        int[] hash = new int[26];
        int l=0;
        int r=0;
        int max =0;
        int maxlength =0;
        while(r<s.length()){
            hash[s.charAt(r)-'A']++;
            max = Math.max(max,hash[s.charAt(r)-'A']);
            int changes = (r-l+1)-max;
            if(changes>k){
                hash[s.charAt(l)-'A']--;
                l++;
            }
            if(changes<=k){
                maxlength= Math.max(maxlength,(r-l+1));
            }
            r++;
        }
        return maxlength;

        //General approach: has extra space
        /* 
        HashMap<Character,Integer> map = new HashMap<>();
        int maxlength=0;
        int start =0;
        for(int i =0; i<s.length(); i++){
            if(map.containsKey(s.charAt(i)) ){
                map.put(s.charAt(i),map.get(s.charAt(i))+1);
            }
            else{
                map.put(s.charAt(i), 1);
            }
            //now, characters to be replaced will be equal to the length of substring - frequency of most frequent character
            int maxfreq = 0;
            for(char ch :map.keySet()){
                if(map.get(ch)>maxfreq){
                    maxfreq = map.get(ch);
                }
            }
            
            int replace = (i-start+1)- maxfreq;

            while(replace>k){
                
                if(map.get(s.charAt(start))==1){
                    map.remove(s.charAt(start));
                }
                else{
                    map.put(s.charAt(start),map.get(s.charAt(start))-1);
                }
                start++;
                for(char ch :map.keySet()){
                    if(map.get(ch)>maxfreq){
                        maxfreq = map.get(ch);
                    }
                }
                
                replace = (i-start+1)- maxfreq;
                
            }
            maxlength = Math.max(maxlength,i-start+1);
        }
        return maxlength;
        */
    }
}
