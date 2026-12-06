class Solution {
    public boolean checkIfPangram(String sentence) {
        int i;
        char ch;
        HashSet<Character> map=new HashSet<>();
        for(i=0; i<sentence.length();i++){
            map.add(sentence.charAt(i));
        }
        for(ch='a'; ch<='z'; ch++){
            if(!map.contains(ch)){
                return false;
            }

        }
        return true;

        
    }
}