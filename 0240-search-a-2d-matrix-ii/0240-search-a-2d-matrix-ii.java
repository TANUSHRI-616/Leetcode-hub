class Solution {
    public boolean searchMatrix(int[][] A, int key) {
        int r=A.length;
        int c=A[0].length;
        int i=0, j=c-1;

        while(i<r && j>=0){
            int val=A[i][j];
            if(val>key){
                j--;

            }
            else if(val<key){
                i++;

            }
            else{
                return true;
            }
        }
        return false;
        
    }
}