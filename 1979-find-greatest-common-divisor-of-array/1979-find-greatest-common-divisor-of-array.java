class Solution {
    public int findGCD(int[] nums) {
        int min=nums[0];
        int max=0;
        int val=1;
        int i;
        for(i=0; i<nums.length; i++){
            if(nums[i]<min){
                min=nums[i];
            }
            else if(nums[i]>max){
                max=nums[i];
            }
        }
        for(i=1; i<=min; i++){
            if(min%i==0 && max%i==0){
                val=i;
              
                
            }
        }

        return val;
        
    }
}