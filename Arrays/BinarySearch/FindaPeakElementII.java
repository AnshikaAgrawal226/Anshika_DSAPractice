public class FindaPeakElementII {
    public int[] findPeakGrid(int[][] mat) {
        int [] ans ={-1,-1};
        int m = mat.length;
        int n = mat[0].length;
        int low = 0;
        int high = n-1;
        while(low<=high){
            int mid = low+(high-low)/2;
            int peak =-1;
            int index =-1;
            for(int i =0; i<m; i++){
                if(mat[i][mid]>peak){
                    peak = mat[i][mid];
                    index = i;
                }
            }
            int left = (mid-1>=0)? (mat[index][mid-1]):-1;
            int right = (mid+1<n)?(mat[index][mid+1]):-1; 
            if(left<peak && right<peak){
                ans[0]= index;
                ans[1]= mid;
                return ans;
            }
            if(left>peak){
                high = mid-1;
            }
            if(right>peak){
                low = mid+1;
            }


        }
        return ans;
    }
}
