class Solution {
    public int mirrorDistance(int n) {
        int num=n;
        int dig,rev=0;
        while(num>0){
            dig=num%10;
            rev=(rev*10)+dig;
            num=num/10;
        }
        return Math.abs(n-rev);
        
    }
}