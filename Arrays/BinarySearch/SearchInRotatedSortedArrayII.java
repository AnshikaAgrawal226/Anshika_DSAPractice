package BinarySearch;
public class SearchInRotatedSortedArrayII {
    public boolean search(int[] nums, int target) {
        int low= 0;
        int high = nums.length-1;
        while(low<=high){
            int mid = (low+high)/2;
            if(nums[mid]==target){
                return true;
            }
            else if (nums[low]==nums[mid] && nums[mid]== nums[high]){
                low = low+1;
                high = high-1;
                continue;
            }
            //right sorted array
            else if(nums[mid]<=nums[high]){
                if(nums[mid]<target && target<=nums[high]){
                    low = mid+1;
                }
                else{
                    high = mid-1;
                }
            }
            //left sorted array
            else{
                if(nums[low]<=target && nums[mid]>target){
                    high = mid-1;
                }
                else{
                    low = mid+1;
                }
            }
        }
        return false;
    }
}
