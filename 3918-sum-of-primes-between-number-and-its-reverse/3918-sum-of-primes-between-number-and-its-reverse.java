class Solution {
    public int sumOfPrimesInRange(int n) {
        int num=n;
        int dig=0,r=0,count=0,sum=0,i,j;
        while(n>0){
            dig=n%10;
            r=r*10+dig;
            n=n/10;
        }
        int a=Math.min(num,r);
        int b=Math.max(num,r);
        for(i=a; i<=b; i++){
            count=0;
            for(j=1; j<=i; j++){
                if(i%j==0){
                    count++;
                }
            }
            if(count==2){
                sum+=i;
            }
        }
        return sum;
        
    }
}