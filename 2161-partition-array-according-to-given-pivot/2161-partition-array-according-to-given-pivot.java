class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
        int ans[]=new int[nums.length];
        int left=0,right=nums.length-1;
        int i,j;

       for(i=0,j=nums.length-1; i<nums.length; i++,j--){
        if(pivot>nums[i]){
            ans[left++]=nums[i];
        }
        if(pivot<nums[j]){
            ans[right--]=nums[j];
        }

       }
       while(left<=right){
        ans[left++]=pivot;
       }
        return ans;
        
    }
}