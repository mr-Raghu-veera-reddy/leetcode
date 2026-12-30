class Solution {
    public void rotate(int[] nums, int k) {
        int n=nums.length;
       /// To improve thr k
       k = k % n; 
        int[] temp=new int[n];
        for(int i=0;i<=n-1;i++){
            temp[(i+k)%n]=nums[i];
        }
        for(int i=0;i<n;i++){
            nums[i]=temp[i];
        }
        System.out.println(Arrays.toString(nums));        
    }
}