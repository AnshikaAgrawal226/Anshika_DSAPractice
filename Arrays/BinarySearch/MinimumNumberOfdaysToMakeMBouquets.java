package BinarySearch;

public class MinimumNumberOfdaysToMakeMBouquets {
    public int minDays(int[] bloomDay, int m, int k) {
        if(bloomDay.length<(long)m*k){
            return -1;
        }

        int min = Integer.MAX_VALUE;
        int max = 0;
        for(int i =0; i<bloomDay.length; i++){
            if(min>bloomDay[i]){
                min = bloomDay[i];
            }
            if(bloomDay[i]>max){
                max= bloomDay[i];
            }
        }
        
        int start = min;
        int end = max;
        while(start<=end){
            int mid = start+(end-start)/2;
            int count =0;
            int bookey=0;
            for(int i =0; i<bloomDay.length; i++){
                if(bloomDay[i]<=mid){
                    count++;
                }
                else{
                    bookey = bookey+ (count/k);
                    count=0;
                }
            }
            bookey = bookey+(count/k);
            if(bookey<m){
                start = mid+1;
            }
            else{
                end = mid-1;
            }
        }
        return start;
    }
}
