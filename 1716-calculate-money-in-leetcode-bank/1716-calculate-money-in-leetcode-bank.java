class Solution {
    public int totalMoney(int n) {
        int curr=1,mon=1;
        int i,sum=0;
        for(i=1; i<=n; i++){
            sum+=curr;
            curr++;
            if(i%7==0){
                mon++;
                curr=mon;
            }

        }
    
     return sum;
        
    }
}