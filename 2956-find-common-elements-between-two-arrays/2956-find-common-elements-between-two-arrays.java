class Solution {
    public int[] findIntersectionValues(int[] nums1, int[] nums2) {
        HashSet<Integer> set1=new HashSet<>();
        HashSet<Integer> set2=new HashSet<>();
        int[] ans=new int[2];

        for(int num:nums1){
            set1.add(num);
        }
        for(int num:nums2){
            set2.add(num);
        }

        for(int num:nums1){
            if(set2.contains(num)){
                ans[0]++;
            }
        }
        for(int num:nums2){
            if(set1.contains(num)){
                ans[1]++;
            }
        }


    return ans;

        
    }
}