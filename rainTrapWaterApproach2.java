  public class rainTrapWaterApproach2 {
 
    public static void rainTrapWaterApproach2(int height[]) {
        int n = height.length;
        int leftMax = height[0];
        int rightMax = height[n - 1];
        int low = 1;
        int ans = 0;
        int high = n - 2;
        while (low <= high) {
            leftMax = Math.max(leftMax, height[low]);
            rightMax = Math.max(rightMax, height[high]);
            if (leftMax < rightMax) {
                ans +=leftMax-height[low];
                low++;
            }else{
                ans+=rightMax-height[high];
                high--;
            }
        }
 
        System.out.println("toatal trapping water is = " + ans);
    }

    public static void main(String[] args) {
        int height[] = {6,0,6};
        rainTrapWaterApproach2(height);
    }
}
    
 
