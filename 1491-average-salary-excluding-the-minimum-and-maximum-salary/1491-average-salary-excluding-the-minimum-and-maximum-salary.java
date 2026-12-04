class Solution {
    public double average(int[] salary) {
        int n=salary.length;
        int min=salary[0];
        int max=salary[n-1];
        int sum=0;
        int i,j;
        for(i=0; i<n; i++){
            if(salary[i]>max){
                max=salary[i];
            }
            if(salary[i]<min){
                min=salary[i];
            }
        }
        double avg;
        for(i=0; i<n; i++){
            sum+=(salary[i]);
        }
        avg=(double)(sum-min-max)/(n-2);
        return avg;
        
    }
}