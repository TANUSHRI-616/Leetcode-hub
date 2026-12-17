class Solution {
    public String reverseWords(String s) {
        String[] words=s.trim().split("\\s+");
        int i;

        StringBuilder result=new StringBuilder();
        for(i=words.length-1; i>=0; i--){
            result.append(words[i]);
            if(i!=0){
                result.append(" ");
            }
        }
        return result.toString();
    }
}