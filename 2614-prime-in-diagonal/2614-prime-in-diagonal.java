class Solution {
    public int diagonalPrime(int[][] nums) {
        int i,j=nums.length-1;
        int n=nums.length,max=0;
        for(i=0; i<nums.length; i++){
            if(isprime(nums[i][i])){
                max=Math.max(max,nums[i][i]);

            }
            if(isprime(nums[i][n-i-1]))
                
          
                max=Math.max(max,nums[i][n-i-1]);
            
    
            

        }
        return max;
        
        
    }
    public boolean isprime(int num){
            int i,count=0,m=0;
            for(i=1; i<=num/i; i++){
                if(num%i==0){
                    if(i==num/i) count++;
                    else count+=2;
                }
            }
            if(count==2){
                

                return true;
            }
            return false;
        }
}