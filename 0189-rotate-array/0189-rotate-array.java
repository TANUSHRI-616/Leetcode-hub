class Solution {
    public void rotate(int[] nums, int k) {
        int n=nums.length;
        int r=k%n;
        reverse(nums,n-r,n-1);
        reverse(nums,0,n-r-1);
        reverse(nums,0,n-1);
        
        
    }
    void reverse(int A[],int i,int j){
        while(i<j){
            int temp=A[i];
            A[i]=A[j];
            A[j]=temp;
            i++; j--;
        }
        

    }
}