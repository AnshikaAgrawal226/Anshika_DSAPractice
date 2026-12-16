package SlidingWindow;

public class MinimumWindowSubstring {
    public String minWindow(String s, String t) {
        int l =0;
        int r =0;
        int count =0;
        int minlength =Integer.MAX_VALUE;
        int minIndex =-1;
        int[] hash = new int[256];
        for (int i =0;i<t.length();i++){
            hash[t.charAt(i)]++;
        }
        while(r<s.length()){
            if(hash[s.charAt(r)]>0){
                count++;
            }
            hash[s.charAt(r)]--;
            while(count==t.length()){
                //minlength = Math.min(minlength,(r-l+1));
                int length = r-l+1;
                if(length<minlength){
                    minlength = length ;
                    minIndex = l;
                }
                
                hash[s.charAt(l)]++;
                if(hash[s.charAt(l)]>0){
                    count--;
                }
                l++;
            }
            r++;
            
        }
        if(minIndex==-1){
            return "";
        }
        String ans = s.substring(minIndex,minIndex+minlength);
        return ans;
    }
}
