class Solution {
    public boolean canMeasureWater(int x, int y, int target) {
        if(target>x+y) return false;
        int max=1;
        int i;
        for(i=1; i<=x|| i<=y; i++){
            if(x%i==0 && y%i==0) max=Math.max(max,i);
        }
        if(target%max!=0) return false;
        return true;
    }
}