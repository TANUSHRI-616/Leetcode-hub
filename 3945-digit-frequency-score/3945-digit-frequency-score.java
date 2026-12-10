class Solution {
    public int digitFrequencyScore(int n) {
       
        
        int sum=0;
        int dig,d;
        while(n>0){
            dig=n%10;
            sum+=dig;
            n=n/10;
        }
        
        return sum;

        
    }
}