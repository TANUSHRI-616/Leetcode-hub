class Solution {
    public boolean squareIsWhite(String s) {
        int ch1=s.charAt(0);
        int ch2=s.charAt(1)-'0';
        if(ch1%2==0 && ch2%2==0) return false;
        else if(ch1%2!=0 && ch2%2!=0) return false;
        else return true;


    }
}