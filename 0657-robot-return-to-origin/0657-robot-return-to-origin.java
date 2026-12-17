class Solution {
    public boolean judgeCircle(String moves) {
        int r=0,c=0;
        char ch;
        for(int i=0;i<moves.length(); i++){
            ch=moves.charAt(i);
            if(ch=='U') r++;
            else if(ch=='D') r--;
            else if(ch=='L') c--;
            else if(ch=='R') c++;
        }
        return (r==0 && c==0);
        
    }
}