import java.util.Stack;

public class TrappingRainWaterStack {
    public static int trap(int[] height) {
        Stack<Integer> stack = new Stack<>();
        int waterTrapped = 0;

        for (int i = 0; i < height.length; i++) {
            // While current bar is higher than the bar at top of stack
            while (!stack.isEmpty() && height[i] > height[stack.peek()]) {
                int top = stack.pop(); // The bottom of the container

                if (stack.isEmpty()) {
                    break; // No left wall to trap water
                }

                int width = i - stack.peek() - 1; // width between the walls
                int boundedHeight = Math.min(height[i], height[stack.peek()]) - height[top];
                waterTrapped += width * boundedHeight;
            }

            stack.push(i); // Push current bar index    
        }

        return waterTrapped;
    }

    public static void main(String[] args) {
        int[] height = {7,0,4,2,5,0,6,4,0,6};
        int result = trap(height);
        System.out.println("Trapped Water: " + result);
    }
}
