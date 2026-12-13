class Solution {
    public boolean validDigit(int n, int x) {
        String s=String.valueOf(n);
        char t=(char)(x+'0');
        boolean res=false;
        int i; 
        if(s.charAt(0)==t){
            return false;
        }
        for(i=1; i<s.length(); i++){
            
                if(s.charAt(i)==t){
                    res=true;
                    break;
                }
            
        }
        return res;
        
    }
}