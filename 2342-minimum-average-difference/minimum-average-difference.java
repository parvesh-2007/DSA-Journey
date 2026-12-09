class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long totalSum = 0;
        for(int i = 0; i<n; i++){
            totalSum += nums[i];
        }
        long rightSum = 0;
        long leftSum = 0;

        long minDiff = Long.MAX_VALUE;
        int minIndex = 0;
        for(int i = 0; i<n; i++){
        leftSum += nums[i];
        rightSum = totalSum - leftSum;

        long leftAvg = leftSum/ (i+1);

        long rightAvg = 0;
        if(i==n-1){
            rightAvg = 0;
        } else{
            rightAvg = rightSum/(n-i-1);
        }
        long absDifference = Math.abs(leftAvg- rightAvg);
        if(absDifference < minDiff){
            minDiff = absDifference;
            minIndex = i;

        }
        }
        return minIndex;
        
    }
}