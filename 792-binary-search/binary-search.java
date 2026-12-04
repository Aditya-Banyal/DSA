class Solution {
    public int search(int[] nums, int target) {
        int lh=0;
        int uh=nums.length-1;
        while(lh<=uh){
            int mid=(lh+uh)/2;
            if(nums[mid]==target)return mid;
            else if(nums[mid]<target)lh=mid+1;
            else{
                uh=mid-1;
            }
        }
        return -1;
    }
}