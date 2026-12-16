package SlidingWindow;

public class CountNumberofNiceSubarrays {
    public int numberOfSubarrays(int[] nums, int k) {
        return countlessequal(nums,k)-countlessequal(nums,k-1);
    }
    public int countlessequal(int[]nums, int k){
        if(k<0){
            return 0;
        }
        int l =0;
        int r =0;
        int count =0;
        int countodd=0;
        while(r<nums.length){
            if(nums[r]%2==1){
                countodd++;
            }
            while(countodd>k){
                if(nums[l]%2==1){
                    countodd--;
                }
                l++;
            }
            count= count+(r-l+1);
            r++;
        }
        return count;
    }
}
