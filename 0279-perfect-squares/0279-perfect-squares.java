class Solution {
    public int numSquares(int n) {

        int a=(int) Math.sqrt(n);
        if(a*a==n) return 1;
        for(int i=1; i*i<=n; i++){
            int b=(int) Math.sqrt(n-i*i);
            if(i*i+b*b==n) return 2;
        }
        while(n%4==0){
            n=n/4;
        }
        if(n%8==7) return 4;

        return 3;
        
    }
}