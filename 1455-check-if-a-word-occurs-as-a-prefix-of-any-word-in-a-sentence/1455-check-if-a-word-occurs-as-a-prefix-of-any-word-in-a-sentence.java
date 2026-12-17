class Solution {
    public int isPrefixOfWord(String sen, String sw) {
        String[] s=sen.split(" ");
        
        for(int i=0; i<s.length; i++){
            if(s[i].startsWith(sw)){
                return i+1;
            }
        }
        return -1;
        
    }
}