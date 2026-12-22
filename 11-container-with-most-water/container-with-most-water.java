class Solution {
    public int maxArea(int[] height) {
        // Optimal Approch 
        int i=0;
        int j=height.length-1;
        int maxArea=0;
        while(i<j){
            int len=j-i;
            int h=Math.min(height[i],height[j]);
            int area=len*h;
            if(area>maxArea){
                maxArea=area;
            }
            if(height[i]>height[j]){
                j--;
            }else{
            i++;
            }
        } 
        return maxArea;


       /*
       
        //Brual Force Approch
        int n=height.length;
        int maxArea=0;
        for(int i=0;i<n;i++){
            int smallArea=0;
            for(int j=i+1;j<n;j++){
                int length=j-i;
                int h=Math.min(height[i],height[j]);
                int area=length*h;
                if(area >= smallArea){
                    smallArea = area;
                }
            }
            if(smallArea >= maxArea){
                maxArea=smallArea;
            }
           
        }
            return maxArea;  

            */
    }
}