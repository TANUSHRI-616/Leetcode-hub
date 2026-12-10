class Solution {
    public int[] findMissingAndRepeatedValues(int[][] grid) {
        int i,j;
        int n=grid.length;
        int[] arr=new int[(n*n)+1];
        int repeated=-1;
        int missing=-1;
        for(i=0; i<grid.length; i++){
            for(j=0; j<grid.length; j++){
                int num=grid[i][j];
                arr[num]++;


                
            }
        }
        for(i=1; i<arr.length; i++){
            if(arr[i]==2){
                repeated=i;
            }
            if(arr[i]==0){
                missing=i;
            }
        }
        return new int[]{repeated,missing};
        
    }
}