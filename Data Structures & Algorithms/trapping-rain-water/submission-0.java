class Solution {
    public int trap(int[] height) {
        int l = 0;
        int r = height.length-1;

        int n = height.length;
        int[] maxleft = new int[n];
        int[] maxright = new int[n];
        if(n == 0){
            return 0;
        }
        maxleft[0]=height[0];
        for(int i =1 ;i<n;i++){
            maxleft[i] = Math.max(maxleft[i-1],height[i]);
        }
        maxright[n-1] = height[n-1];
        for(int i = n-2;i>=0;i--){
            maxright[i] = Math.max(maxright[i+1],height[i]);
        }
        int res = 0;
        for(int i = 0;i<n;i++){
            res += Math.min(maxright[i],maxleft[i]) -height[i];
        }
        
        return res;
    }
}