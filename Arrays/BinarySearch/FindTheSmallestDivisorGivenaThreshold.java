public class FindTheSmallestDivisorGivenaThreshold {
    public int smallestDivisor(int[] nums, int threshold) {
        int low= 1;
        int max =0;
        for(int i =0; i<nums.length; i++){
            if(nums[i]>max){
                max = nums[i];
            }
            
        }
        int high = max;
        while(low<=high){
            int mid = low+(high-low)/2;
            int sum=0;
            for(int i=0; i<nums.length; i++){
                if(nums[i]%mid==0){
                    sum = sum+(nums[i]/mid);
                }
                else{
                    sum = sum+(nums[i]/mid)+1;
                }
            }
            if(threshold>=sum){
                high = mid-1;
            }
            else{
                low = mid+1;
            }
        }
        return low;

    }
}
