class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        int i,j;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(i=0; i<arr.length; i++){
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }
        HashSet<Integer> set=new HashSet<>();
        for(int n:map.values()){
            if(!set.add(n)){
                return false;
            }
        }
        return true;
        
    }
}