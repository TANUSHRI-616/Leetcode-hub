class Solution {
    public int smallestNumber(int n, int t) {
        int dig,prod=1;
        for(int i=n; i<=100; i++){
            int a=i;
            prod=1;
            while(a>0){
                dig=a%10;
                prod*=dig;
                a=a/10;

                
            }
            if(prod%t==0){
                return i;
            
            }
            
        }
        return 0;
        
    }
}