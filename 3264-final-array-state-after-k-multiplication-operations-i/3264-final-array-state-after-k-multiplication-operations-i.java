class Solution {
    public int[] getFinalState(int[] nums, int k, int mul) {
        
        int i;
        while(k>0){
            int min=Integer.MAX_VALUE;
            for(i=0; i<nums.length; i++){
                min=Math.min(min,nums[i]);
            }
            for(i=0; i<nums.length; i++){
                if(nums[i]==min){
                    nums[i]=nums[i]*mul;
                    break;
                }
            }
            k--;
        }
        return nums;
    }
}