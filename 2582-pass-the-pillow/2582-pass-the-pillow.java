class Solution {
    public int passThePillow(int n, int time) {
        int p=1,i=0,per=1;
        for(i=1; i<=time; i++){
            per+=p;
            if(per==1){
                p=1;
            }
            if(per==n){
                p=-1;
            }
        }
        return per;

        
    }
}