class Solution {
    public int gcdOfOddEvenSums(int n) {
        int i;
   
        int temp=0;
        int evesum=0;
        int oddsum=0;
        for(i=1; i<=2*n; i++){
            if(i%2==0){
                evesum+=i;
            }
            else{
                oddsum+=i;
            }
            
                
            }
            while(evesum!=0){
                temp=evesum;
                evesum=oddsum%evesum;
                oddsum=temp;
            }
            return oddsum;
    }
}