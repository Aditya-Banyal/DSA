class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer>mp=new HashMap<>();
        int[] ans=new int[2];
        for(int i=0;i<nums.length;i++){
            int rem=target-nums[i];
            if(mp.containsKey(rem)){
                ans[0]=mp.get(rem);
                ans[1]=i;
                return ans;
            }
            mp.put(nums[i],i);
        }
        return ans;
    }
}