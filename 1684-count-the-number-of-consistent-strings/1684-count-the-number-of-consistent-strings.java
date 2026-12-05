class Solution {
    public int countConsistentStrings(String allowed, String[] words) {
        HashSet<Character> set=new HashSet<>();
        int i,j;
        int count=0;
        boolean flag=true;
        for(i=0; i<allowed.length(); i++){
            set.add(allowed.charAt(i));
        }
        for(i=0; i<words.length; i++){
            flag=true;
            for(j=0; j<words[i].length(); j++){
                
                if(!set.contains(words[i].charAt(j))){
                flag=false;
                break;

            }
            }
            if(flag){
                count++;
            }
        }
        return count;

        
    }
}