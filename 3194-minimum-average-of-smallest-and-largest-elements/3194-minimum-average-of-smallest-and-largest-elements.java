class Solution {
    public double minimumAverage(int[] nums) {
        int k=0,i=0;
        int n=nums.length;
        double[] avg=new double[n/2];
        double min=Double.MAX_VALUE;
        
        Arrays.sort(nums);
        while(i<n/2){
            avg[k++]=(nums[i]+nums[n-i-1])/2.0;
            i++;
        }
        for(i=0; i<avg.length; i++){
            min=Math.min(min,avg[i]);
        }
        return (double)min;
    }
}