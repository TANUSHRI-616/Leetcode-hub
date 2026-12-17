class Solution {
    public void moveZeroes(int[] nums) {
        int i;
        int s,e;
        s=0;
        int temp;
        e=nums.length-1;
        for(i=0;i<nums.length; i++){
            
            if(nums[i]!=0){
                temp=nums[s];
                nums[s]=nums[i];
                nums[i]=temp;
                s++;
                
                

            }

        }
        System.out.print(nums);
        
    }
}