class Solution {
    public int mostWordsFound(String[] sentences) {
        int max=0;
        for(String s:sentences){
            String B[]=s.split(" ");
            max=Math.max(max,B.length);
        }
        return max;
        
    }
}