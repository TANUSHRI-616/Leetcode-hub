class Solution {
    public int digitFrequencyScore(int n) {
        int[] freq=new int[10];
        int num=n;
        int sum=0;
        int dig,d;
        while(num>0){
            dig=num%10;
            sum+=dig;
            num=num/10;
        }
        
        return sum;

        
    }
}