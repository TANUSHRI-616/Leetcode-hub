class Solution {
    public int diagonalSum(int[][] mat) {
        int i;
        int sum=0;
        int n=mat.length;
        int j2=mat.length-1;
        for(i=0; i<mat.length; i++){
           if(i==j2) sum+=mat[i][i];
           else sum+=mat[i][i]+mat[i][j2];
           j2--;
            
        }
        
        return sum;
    }
}