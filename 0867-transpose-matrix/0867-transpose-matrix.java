class Solution {
    public int[][] transpose(int[][] matrix) {
        int i,j;
        int m=matrix.length;
        int n=matrix[0].length;
        int[][] arr=new int[n][m];
        int temp=0;
        for(i=0; i<n; i++){
            for(j=0; j<m; j++){
                
                arr[i][j]=matrix[j][i];
                
            }
        }
        return arr;
        
    }
}