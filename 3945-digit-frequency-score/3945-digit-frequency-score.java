class Solution {
    public int digitFrequencyScore(int n) {
        int[] freq=new int[10];
        int num=n;
        int sum=0;
        int dig,d;
        while(num>0){
            dig=num%10;
            freq[dig]++;
            num=num/10;
        }
        for(d=0; d<10; d++){
            sum+=d*freq[d];
        }
        return sum;

        
    }
}