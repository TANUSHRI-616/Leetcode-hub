class Solution {
    public String reversePrefix(String word, char ch) {
        int i;
        int l,r=-1;
        StringBuilder s=new StringBuilder();
        for(i=0; i<word.length(); i++){
            if(word.charAt(i)==ch){
                r=i;
                break;
            }
        }
        if(r==-1){
            return word;
        }
        for(i=r; i>=0; i--){
            s.append(word.charAt(i));
        }
        for(i=r+1; i<word.length(); i++){
            s.append(word.charAt(i));
        }
        
        return s.toString();
    }
}