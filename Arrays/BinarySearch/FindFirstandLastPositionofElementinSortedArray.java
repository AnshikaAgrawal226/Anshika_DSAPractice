public class FindFirstandLastPositionofElementinSortedArray {
    public int[] searchRange(int[] nums, int target) {
           int[] ans = {-1,-1};
        int start = 0; 
        int end = nums.length-1;
        int flag=0;
        if(nums.length ==0){
            return ans;
        }
        while(start<=end){
            int mid = (start+end)/2;
            if(nums[mid]<target){
                start = mid+1;
            }
            if(nums[mid]>target){
                end = mid-1;
            }
            if(nums[mid]==target){
                end = mid-1;
                flag++;
            }
            
        }
        if(flag==0){
            ans[0] = -1;
            ans[1] =-1;
            return ans; 
        }
        ans[0] = start;

        start = 0; 
        end = nums.length-1;
        while(start<=end){
            int mid = (start+end)/2;
            if(nums[mid]<target){
                start = mid+1;
            }
            if(nums[mid]>target){
                end = mid-1;
            }
            if(nums[mid]==target){
                start = mid+1;
            }
            
        }
        ans[1] = end;

        return ans;
        
    }
}
