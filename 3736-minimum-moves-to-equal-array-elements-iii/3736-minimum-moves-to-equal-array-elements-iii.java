class Solution {
    public int minMoves(int[] nums) {
        int i,count=0,max=0;
        for(i=0; i<nums.length; i++){
            if(nums[i]>max){
                max=nums[i];
            }

        }
        for(i=0; i<nums.length; i++){
            count+=(max-nums[i]);
        }
        return count;
        
    }
}