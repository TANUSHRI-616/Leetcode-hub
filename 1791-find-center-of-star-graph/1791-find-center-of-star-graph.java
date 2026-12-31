class Solution {
    public int findCenter(int[][] e) {
        int m=e.length;
        int n=e[0].length;
        int cent=0,i,j;
        int cnt[]=new int[m+2];
        for(i=0; i<m; i++){
            for(j=0; j<n; j++){
                cnt[e[i][j]]++;

            }
        }
        for(i=1; i<=m+1; i++){
            if(cnt[i]==m) cent=i;
        }
        return cent;
        
    }
}