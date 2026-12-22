class Solution {
    public int firstMatchingIndex(String s) {
        int i,j;
        int flag=-1;
        int n=s.length();
        char arr[]=s.toCharArray();
        for(i=0; i<n; i++){
            if(arr[i]==arr[n-i-1]){
                flag=i;
                break;
            }
        }
        return flag;
        
    }
}