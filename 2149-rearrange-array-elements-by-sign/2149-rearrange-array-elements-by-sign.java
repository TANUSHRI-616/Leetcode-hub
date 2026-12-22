class Solution {
    public int[] rearrangeArray(int[] nums) {
        int n=nums.length;
        int[] pos=new int[n/2];
        int[] neg=new int[n/2];
        int i,k=0,j=0;
        for(i=0; i<n; i++){
            if(nums[i]>0){
                pos[k++]=nums[i];
            }
            else{
                neg[j++]=nums[i];
            }
        }
        k=0;j=0;
        for(i=0;i<nums.length; i++){
            if(i%2==0){
                nums[i]=pos[k++];
            }
            else{
                nums[i]=neg[j++];
            }
        }
        return nums;
        
    }
}