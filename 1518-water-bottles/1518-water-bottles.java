class Solution {
    public int numWaterBottles(int numBottles, int numExchange) {
        int full=numBottles;
        int sum=numBottles;
        int empty=full;
        while(empty>=numExchange){
            full=empty/numExchange;
            empty=(empty%numExchange)+full;
            sum+=full;
        }
        return sum;
    }
}