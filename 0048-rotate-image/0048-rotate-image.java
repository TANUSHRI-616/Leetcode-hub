class Solution {
    public void rotate(int[][] A) {
        Transpose(A);
        for(int i=0; i<A.length; i++){
            reverse(A[i]);
        }
        
    }
    public void Transpose(int A[][]){
        for(int i=0; i<A.length; i++){
            for(int j=i+1; j<A[0].length; j++){
                int temp=A[i][j];
                A[i][j]=A[j][i];
                A[j][i]=temp;
            }
        }
    
    }
    public void reverse(int A[]){
        int i=0;
        int j=A.length-1;
        while(i<j){
            int temp=A[i];
            A[i]=A[j];
            A[j]=temp;
            i++; j--;
        }
    
    }
}