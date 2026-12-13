class Solution {
    public boolean checkGoodInteger(int n) {
        int dig=0,digsum=0,sqsum=0;
        int num=n;
        while(n>0){
            dig=n%10;
            digsum+=dig;
            sqsum+=(dig*dig);
            n=n/10;

        }
        if(sqsum-digsum>=50){
            return true;
        }
        return false;
        
    }
}