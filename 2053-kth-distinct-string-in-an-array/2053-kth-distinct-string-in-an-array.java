class Solution {
    public String kthDistinct(String[] arr, int k) {
        int i;
        HashMap<String,Integer> map=new HashMap<>();
        for(i=0; i<arr.length; i++){
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }
        for(i=0; i<arr.length; i++){
            if(map.get(arr[i])==1){
                k--;
                if(k==0){
                    return arr[i];
                }
            }
        }
        return "";

        
    }
}