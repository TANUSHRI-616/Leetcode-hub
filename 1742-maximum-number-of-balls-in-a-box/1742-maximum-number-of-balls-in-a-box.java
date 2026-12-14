class Solution {
    public int countBalls(int lowLimit, int highLimit) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int sum=0,dig=0,max=0,i;
        for(i=lowLimit; i<=highLimit; i++){
            int n=i;
             sum=0;
            while(n>0){
                dig=n%10;
                sum+=dig;
                n=n/10;
            }
            map.put(sum,map.getOrDefault(sum,0)+1);
           
        }
        for(int a:map.values()){
            if(a>max){
                max=a;
            }
        }
        return max;
        
    }
}