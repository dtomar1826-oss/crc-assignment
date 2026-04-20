// Two-pointer solution for Trapping Rain Water problem
public class TrappingRainWater {

    public static int trap(int[] height) {
        int n = height.length;
        if (n == 0) return 0;

        int left = 0;             // Left pointer
        int right = n - 1;        // Right pointer
        int leftMax = 0;          // Max height from the left
        int rightMax = 0;         // Max height from the right
        int trappedWater = 0;     // Accumulated trapped water

        while (left < right) {
            if (height[left] < height[right]) {
                // Process left pointer
                if (height[left] >= leftMax) {
                    // Update leftMax if current bar is taller
                    leftMax = height[left];
                } else {
                    // Water trapped = difference between leftMax and current height
                    trappedWater += leftMax - height[left];
                }
                left++; // Move left pointer inward
            } else {
                // Process right pointer
                if (height[right] >= rightMax) {
                    // Update rightMax if current bar is taller
                    rightMax = height[right];
                } else {
                    // Water trapped = difference between rightMax and current height
                    trappedWater += rightMax - height[right];
                }
                right--; // Move right pointer inward
            }
        }

        return trappedWater;
    }

    // Example usage and test
    public static void main(String[] args) {
        int[] height = {0,1,0,2,1,0,1,3,2,1,2,1};
        int result = trap(height);
        System.out.println("Trapped water: " + result + " units"); // Expected output: 6
    }
}