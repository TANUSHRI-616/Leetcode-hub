class Solution {
    public List<Integer> luckyNumbers(int[][] mat) {
        List<Integer> l=new ArrayList<>();
        int i,j,k;
        
        
        for(i=0; i<mat.length; i++){
            int col=0,min=Integer.MAX_VALUE; int max=Integer.MIN_VALUE;
            for(j=0; j<mat[0].length; j++){
                if(mat[i][j]<min){
                    min=mat[i][j];
                    col=j;
                }
            }
            for(k=0; k<mat.length; k++){
                    max=Math.max(max,mat[k][col]);
                }
                if(max==min){
                l.add(min);
            }
            
        }
        
        return l;
        
    }
}