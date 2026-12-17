class Solution {
    public int pivotIndex(int[] nums) {
        int i,j;
        
        
        for(i=0; i<nums.length; i++){
            int leftsum=0,rightsum=0;
            for(j=0; j<i; j++){
                leftsum+=nums[j];
            }
            for(j=i+1; j<nums.length; j++){
                rightsum+=nums[j];
            }
            if(leftsum==rightsum){
                return i;
            }
            
        }
        return -1;
        
    }
}