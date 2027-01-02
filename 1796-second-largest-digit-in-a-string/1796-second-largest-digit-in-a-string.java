class Solution {
    public int secondHighest(String s) {
        int n=0;
            int max1=-1;
            int max2=-1;
        for(int i=0; i<s.length(); i++){
            char ch=s.charAt(i);
            
            if(Character.isDigit(ch)){
                n=ch-'0';
                if(n>max1){
                    max2=max1;
                    max1=n;
                }else if(n<max1 &&n>max2){
                    max2=n;
                }
            }
        }
        if(max1==max2) return -1;
        return max2;
        
    }
}