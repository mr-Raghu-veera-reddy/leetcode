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
    
        return idx;
    }
    public int[] searchRange(int[] nums, int target) {
        int[] result={-1,-1};
        int first=firstOcc(nums,target);
        if(first==-1){
            return result;
        }
        int last=lastOcc(nums,target);
        return new int[] {first,last};
        
    }
}