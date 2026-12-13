class Solution {
    public String trafficSignal(int timer) {
        String state=" ";
        if(timer==0){
            state="Green";
        }
        else if(timer==30){
            state="Orange";
        }
        else if(timer>30 && timer<=90){
            state="Red";
        }
        else{
            state="Invalid";
        }
        return state;
        
    }
}