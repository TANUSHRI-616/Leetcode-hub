class Solution {
    public int singleNumber(int[] nums) {
        int i,j;

        int result=0;
        for(i=0; i<nums.length; i++){
           
           result=result^nums[i];

        }
        return result;
        
        
        
    }
}