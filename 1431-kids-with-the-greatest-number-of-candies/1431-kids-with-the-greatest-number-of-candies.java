class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        List<Boolean> list=new ArrayList<>();
        int i,j;
        int max=1;
        for(i=0; i<candies.length; i++){
            if(candies[i]>max){
                max=candies[i];
            }
            
            
        }
        for(i=0; i<candies.length; i++){
            if(candies[i]+extraCandies>=max){
                list.add(true);
            }
            else{
                list.add(false);
            }
        }
        
        return list;
        
        
    }
}