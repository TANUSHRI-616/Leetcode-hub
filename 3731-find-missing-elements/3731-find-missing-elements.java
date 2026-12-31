class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        int i,j;
        List<Integer> res=new ArrayList<>();
        int min=Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE;
        Arrays.sort(nums);
        for(i=0; i<nums.length; i++){
            min=Math.min(min,nums[i]);
            max=Math.max(max,nums[i]);
        }
        for(i=min; i<=max; i++){
             res.add(i);
        }
        for(int n:nums){
            res.remove(Integer.valueOf(n));
        }
        
        return res;
        
    }
}