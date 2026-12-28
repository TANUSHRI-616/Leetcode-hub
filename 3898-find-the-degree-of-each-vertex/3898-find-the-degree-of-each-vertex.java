class Solution {
    public int[] findDegrees(int[][] matrix) {
        int[] arr=new int[matrix.length];
        int i,j;
        for(i=0; i<matrix.length; i++){
           
            for(j=0; j<matrix[0].length; j++){
                if(matrix[i][j]==1){
                    arr[i]=arr[i]+matrix[i][j];
            
                }
                

            }
        }
        return arr;
        
    }
}