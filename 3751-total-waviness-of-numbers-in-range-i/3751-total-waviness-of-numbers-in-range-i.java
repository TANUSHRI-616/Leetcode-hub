class Solution {
    public int totalWaviness(int num1, int num2) {
        int p=0; 
        int v=0;
        for(int j=num1; j<=num2; j++){
            int i=j;
            if(i>=100){
                int dig1=i%10;
                i=i/10;
                int dig2=i%10;
                i=i/10;
                while(i>0){
                    int dig3=i%10;
                    if(dig2>dig1 && dig2>dig3)p++;
                    if(dig2<dig1 && dig2<dig3)v++;
                    dig1=dig2;
                    dig2=dig3;
                    i=i/10;
                }
            }
        }
        return p+v;
        
    }
}