class Solution {
    public int numberOfSpecialChars(String word) {
        int count=0;
        for(char ch='a'; ch<='z'; ch++){
            if(word.indexOf(ch)>=0 && (word.indexOf(Character.toUpperCase(ch)))>=0){
                count++;
            }
        }
        return count;
        
    }
}