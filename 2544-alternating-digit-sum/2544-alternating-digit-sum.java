class Solution {
    public int alternateDigitSum(int n) {
        int dig=0,sum=0;
        int count=0;
        while(n!=0){
            dig=n%10;
            count++;
            if(count%2!=0){
                sum+=dig;
            }
            else{
                sum-=dig;
            }
            n=n/10;
        }
        if(count%2==0){
            sum=-sum;
        }
        return sum;

        
    }
}