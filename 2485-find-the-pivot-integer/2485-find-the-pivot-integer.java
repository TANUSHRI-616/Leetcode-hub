class Solution {
    public int pivotInteger(int n) {
        int l=1,r=n,x=1;
        int sum=n*(n+1)/2;
        x=(int)Math.sqrt(sum);
        
        if(x*x==sum){
            return x;
        }
        return -1;

        
    }
}