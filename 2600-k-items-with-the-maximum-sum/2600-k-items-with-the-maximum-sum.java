class Solution {
    public int kItemsWithMaximumSum(int numOnes, int numZeros, int neg, int k) {
        if(k<numOnes) return k;
        int sum=0;
        int s=0;
        if(k>numOnes+numZeros){
            s=numOnes+numZeros;
            sum=numOnes;
            k=k-s;
            
            sum=numOnes;
            if(neg>=k){
                sum=sum-k;
                neg=neg-k;
            }
            return sum;

        }
        return numOnes;
    }
}