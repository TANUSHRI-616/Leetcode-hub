class Solution {
    public boolean backspaceCompare(String s, String t) {
        int i,j;
        StringBuilder s1=new StringBuilder();
        StringBuilder s2=new StringBuilder();
        for(i=0; i<s.length();i++){
            if(s.charAt(i)!='#'){
                s1.append(s.charAt(i));
            }
            else if(s1.length()>0){
                s1.deleteCharAt(s1.length()-1);
            }
        }
        for(i=0; i<t.length();i++){
            if(t.charAt(i)!='#'){
                s2.append(t.charAt(i));
            }
            else if(s2.length()>0){
                s2.deleteCharAt(s2.length()-1);
            }
        }
        if(s1.toString().equals(s2.toString())){
            return true;
        }
        return false;
    }
}