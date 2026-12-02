class Solution {
    public int findPermutationDifference(String s, String t) {
        char ch;
        int ind=0,sum=0,diff=0,i;
        for(i=0; i<s.length();i++){
            diff=0;
            ch=s.charAt(i);
            ind=t.indexOf(ch);
            diff=Math.abs(i-ind);
            sum+=diff;
        }
        return sum;
    }
}