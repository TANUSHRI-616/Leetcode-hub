class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        int i,j;
        List<Integer> res=new ArrayList<>();
        int min=Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE;
        HashSet<Integer> set=new HashSet<>();

        for(i=0; i<nums.length; i++){
            min=Math.min(min,nums[i]);
            max=Math.max(max,nums[i]);
            set.add(nums[i]);
        }
        
        for(i=min; i<=max; i++){
            if(!set.contains(i)) res.add(i);
        }
        
        return res;
        
    }
}