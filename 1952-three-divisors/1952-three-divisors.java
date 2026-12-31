class Solution {
    public boolean isThree(int n) {
        int i,cnt=0;
        for(i=1; i<=n/i; i++){
            if(n%i==0){
                if(i!=n/i) cnt+=2;
                else cnt++;
            }
        }
        if(cnt==3) return true;
        return false;
        
    }
}