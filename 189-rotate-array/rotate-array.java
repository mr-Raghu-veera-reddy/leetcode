class Solution {
    static int[] reverse(int[] nums,int start,int end){
        while(start<end){
            int temp=nums[start];
            nums[start]=nums[end];
            nums[end]=temp;
            start++;
            end--;
        }
        return nums;    
    
    }
    public void rotate(int[] nums, int k) {
        int n=nums.length;
        k=k%n;
        

        int[] rotate1=reverse(nums,0,n-1);
        int[] rotate2=reverse(rotate1,0,k-1);
        int[] rotate3=reverse(rotate2,k,n-1);

        for(int i=0;i<n;i++){
            nums[i]=rotate3[i];
        }
        System.out.println(Arrays.toString(nums));








    //     int n=nums.length;
    //    /// To improve thr k
    //    k = k % n; 
    //     int[] temp=new int[n];
    //     for(int i=0;i<=n-1;i++){
    //         temp[(i+k)%n]=nums[i];
    //     }
    //     for(int i=0;i<n;i++){
    //         nums[i]=temp[i];
    //     }
    //     System.out.println(Arrays.toString(nums));        
    }
}