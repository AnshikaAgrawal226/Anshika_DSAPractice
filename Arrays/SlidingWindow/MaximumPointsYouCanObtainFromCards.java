package SlidingWindow;

public class MaximumPointsYouCanObtainFromCards {
    public int maxScore(int[] cardPoints, int k) {
        int maxsum =0;
        int lsum =0;
        int rsum =0;
        int r = cardPoints.length-1;
        for(int i =0; i<k; i++){
            lsum+=cardPoints[i];
        }
        maxsum = lsum;
        for(int i =k-1;i>=0; i--){
            lsum-=cardPoints[i];
            rsum +=cardPoints[r];
            r--;
            maxsum = Math.max(maxsum,lsum+rsum); 

        }
        return maxsum;
    }
}
