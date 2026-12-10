class Solution {
    public int digitFrequencyScore(int n) {
       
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