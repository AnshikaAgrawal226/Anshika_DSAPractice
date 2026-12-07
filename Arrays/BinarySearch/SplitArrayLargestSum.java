public class SplitArrayLargestSum {
    public int splitArray(int[] nums, int k) {
        if(k>nums.length){
            return -1;
        }
        //lower limit = maximum element
        //upper limit = sum of elelements
        int max = nums[0];
        int sum =0;
        for(int i =0; i<nums.length ;i++){
            sum = sum+nums[i];
            if(nums[i]>max){
                max = nums[i];
            }
        }
        int low = max;
        int high = sum;
        while(low<=high){
            int mid = low+(high-low)/2;
            sum =nums[0];
            int num = 1;
            for(int i=1; i<nums.length; i++){
                if(sum+nums[i]>mid){
                    num++;
                    sum= nums[i];
                }
                else{
                    sum = sum+ nums[i];
                }
            }
            if(num<=k){
                high = mid-1;
            }
            else{
                low = mid+1;
            }
        }
        return low;
    }
}
