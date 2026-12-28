class Solution {
    public boolean canAliceWin(int n) {
        if(n<10) return false;
        int remove=10,turn =0;
        while(n>=remove && remove>0){
            n=n-remove;
            turn=1-turn;
            remove--;

        }
        return turn==1;
        
    }
}