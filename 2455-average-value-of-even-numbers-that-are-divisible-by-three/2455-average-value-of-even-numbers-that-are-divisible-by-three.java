class Solution {
    public int averageValue(int[] arr) {
        int i,sum=0,count=0;
        for(i=0; i<arr.length; i++){
            if(arr[i]%2==0 && arr[i]%3==0){
                sum+=arr[i];
                count++;
            }
        }
        if(count==0) return 0;
        return sum/count;
        
    }
}