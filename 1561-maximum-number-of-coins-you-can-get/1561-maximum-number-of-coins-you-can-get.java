class Solution {
    public int maxCoins(int[] piles) {
        int i,sum=0;
        int n=piles.length;
        Arrays.sort(piles);
        for(i=n/3; i<n; i+=2){
            sum+=piles[i];
        }
        return sum;
        
    }
}