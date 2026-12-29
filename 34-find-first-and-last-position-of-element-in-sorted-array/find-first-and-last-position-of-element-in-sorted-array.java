class Solution {
     static int firstOcc(int[] nums,int target){
        int low=0;
        int high=nums.length-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(nums[mid]>=target){
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        if(low>=nums.length || nums[low]!=target){
            return -1;
        }
        return low;
    }

    static int lastOcc(int[] nums,int target){
        int low=0;
        int high=nums.length-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(nums[mid]>target){
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        int idx=low-1;
        if(idx<0 || nums[idx]!=target){
            return -1;
        }
        return idx;
    }
    public int[] searchRange(int[] nums, int target) {
        int first=firstOcc(nums,target);
        int last=lastOcc(nums,target);
        return new int[] {first,last};
        
    }
}