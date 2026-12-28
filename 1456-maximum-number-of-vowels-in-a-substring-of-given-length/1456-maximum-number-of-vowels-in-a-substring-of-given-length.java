class Solution {
    public int maxVowels(String s, int k) {
        int count=0;
        int max=0;
        int i;
    
        String v="aeiou";
        for(i=0; i<k; i++){
            if(v.indexOf(s.charAt(i))!=-1){
                count++;
            }
        }
        max=count;
        for(i=k; i<s.length(); i++){
            if(v.indexOf(s.charAt(i))!=-1){
                count++;
            }
            if(v.indexOf(s.charAt(i-k))!=-1){
                count--;
            }
            max=Math.max(max,count);

        }
        return max;
        
    }
}