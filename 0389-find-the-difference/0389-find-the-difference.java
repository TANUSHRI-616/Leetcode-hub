class Solution {
    public char findTheDifference(String s, String t) {
        int[] freq=new int[26];
    
        int i;
        for(i=0; i<s.length();i++){
            freq[s.charAt(i)-'a']++;
            freq[t.charAt(i)-'a']--;
        }
        freq[t.charAt(t.length()-1)-'a']--;
        for(i=0; i<26; i++){
            if(freq[i]<0){
                return (char)(i+'a');

            }
        }
        return ' ';
    }
}