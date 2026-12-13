package SlidingWindow;

public class MaxConsecutiveOnesIII {
    //optimised approach
    public int longestOnes(int[] nums, int k) {
        int maxlength =0;
        int l =0;
        int r= 0;
        int count =0;
        while(r<nums.length){
            if(nums[r]==0){
                count++;
            }
                if(count>k){
                   
                    if(nums[l]==0){
                        count--;
                    }
                    l++;
                }
                if(count<=k){
                    int length = r-l+1;
                    maxlength = Math.max(maxlength,length);
                }
            
            r++;
        }
        return maxlength;
    }

    //General Approach
    /*
    public int longestOnes(int[] nums, int k) {
        //your code goes here
        int maxlength =0;
        //int length =0;
        int l =0;
        int r= 0;
        int count =0;
        while(r<nums.length){
            if(nums[r]==0){
                count++;
                while(count>k){
                    int length = r-l;
                    maxlength = Math.max(maxlength,length);
                    if(nums[l]==0){
                        count--;
                    }
                    l++;
                }
            }
            r++;
        }
        int length = r-l;
        maxlength = Math.max(maxlength,length);
        return maxlength;
    }
    */
}
