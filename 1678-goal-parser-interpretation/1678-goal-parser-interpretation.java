class Solution {
    public String interpret(String command) {
        int i;
        StringBuilder s=new StringBuilder();
        for(i=0; i<command.length(); i++){
            if(command.charAt(i)=='G'){
                s.append("G");
            }
            else if(command.charAt(i)=='('&& command.charAt(i+1)==')' ){
                s.append("o");
            }
            else if(command.charAt(i)=='(' && command.charAt(i+1)=='a'){
                s.append("al");
            }
        }
        return s.toString();
    }
}