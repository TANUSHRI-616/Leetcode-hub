class Solution {
    public boolean isGood(int[] nums) {
        int max=0;
        int n=nums.length;
        int[] count=new int[201];
        for(int num: nums){
            count[num]++;
        }
        if(count[n-1]!=2) return false;
        for(int i=1; i<n-1; i++){
            if(count[i]!=1) return false;
        }
        return true;
        
    }
}