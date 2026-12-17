class Solution {
    public String reverseVowels(String s) {
        int l=0;
        int r=s.length()-1;
        Set<Character> set=new HashSet<>(Set.of('a','e','i','o','u','A','E','I','O','U'));
        char[] arr=s.toCharArray();
        
        while(l<r){
            if(set.contains(arr[l]) && set.contains(arr[r]) ){
                char temp=arr[l];
                arr[l]=arr[r];
                arr[r]=temp;
                l++; r--;

            }
            else if(!set.contains(arr[l])){
                l++;
            }
            else{
                r--;
            }
            
        }
        return String.valueOf(arr);
        
    }
}