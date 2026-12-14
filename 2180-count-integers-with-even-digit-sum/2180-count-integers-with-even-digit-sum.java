class Solution {
    public int countEven(int num) {
        int dig=0,count=0,sum=0,i;
        int n=num;
        for(i=1; i<=n;i++){
            sum=0;
            int a=i;
            while(a>0){
            dig=a%10;
            sum+=dig;
            
            a=a/10;
        }
        if(sum%2==0){
                count++;
            }
        }
        return count;
        
    }
}