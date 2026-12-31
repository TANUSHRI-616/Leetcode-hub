class Solution {
    public int[] distributeCandies(int can, int num) {
        int[] ans=new int[num];
        int i=0;
        int give=0;
        while(can>0){
            give=Math.min(can,i+1);
            ans[i%num]+=give;
            can=can-give;
            i++;
        }
        return ans;
        
    }
}