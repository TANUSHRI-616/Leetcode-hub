class Solution {
    public String firstPalindrome(String[] words) {
        int i,j;
        int l=-1,r=-1;
        char temp;

        for(i=0; i<words.length; i++){
          
                String word=words[i];
                l=0; r=word.length()-1;
                boolean flag=true;
                while(l<r){
                    if(word.charAt(l)!=word.charAt(r)){
                        flag=false;
                        break;
                    }
                    l++;
                    r--;

                    
                    


                }
                if(flag){
                    return word;
                }
            
        }
        return "";
        
    }
}