package SlidingWindow;

import java.util.HashMap;

public class SubarraysWithKDifferentIntegers {
    public int subarraysWithKDistinct(int[] nums, int k) {
        return countlessequal(nums,k)-countlessequal(nums,k-1);
    }
    public int countlessequal(int[]nums, int k){
        if(k<0){
            return 0;
        }
        int l =0;
        int r =0;
        HashMap<Integer,Integer> map = new HashMap<>();
        int count =0;
        while(r<nums.length){
            //set.add(nums[r]);
            if(map.containsKey(nums[r])){
                map.put(nums[r],map.get(nums[r])+1);
            }
            else{
                map.put(nums[r],1);
            }
            
            while(map.size()>k){
                if(map.get(nums[l])==1){
                    map.remove(nums[l]);
                }
                else{
                    map.put(nums[l], map.get(nums[l])-1);
                }
                l++;
                
            }
            count= count+(r-l+1);
            r++;
        }
        return count;
    }
}
