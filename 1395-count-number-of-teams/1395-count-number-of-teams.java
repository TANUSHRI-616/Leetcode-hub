class Solution {
    public int numTeams(int[] rating) {
        int i,j,k;
        int count=0;
        int n=rating.length;
        for(i=0; i<n; i++){
            for(j=i+1; j<n; j++){
                for(k=j+1; k<n; k++){
                    if(rating[i]<rating[j]&&rating[j]<rating[k]||rating[i]>rating[j]&&rating[j]>rating[k]){
                        count++;
                    }
                }
            }
        }
        return count;
        
    }
}