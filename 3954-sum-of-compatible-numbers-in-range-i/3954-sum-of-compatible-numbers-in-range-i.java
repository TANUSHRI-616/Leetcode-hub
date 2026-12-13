class Solution {
    public int sumOfGoodIntegers(int n, int k) {
        int a=Math.max(1,n-k);
        int b=n+k;
        int sum=0,i;
        for(i=a; i<=b;i++){
            if(Math.abs(n-i)<=k && (n&i)==0){
                sum+=i;
            }
        }
        return sum;
        
    }
}