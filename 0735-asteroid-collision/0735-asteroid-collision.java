

class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> stack = new Stack<>();
        
        for (int i = 0; i < asteroids.length; i++) {
            int ast = asteroids[i];
            boolean alive = true;
            
            while (alive && !stack.isEmpty() && ast < 0 && stack.peek() > 0) {
                if (stack.peek() < -ast) {
                    stack.pop(); // Top asteroid explodes; keep checking
                } else if (stack.peek() == -ast) {
                    stack.pop(); // Both asteroids explode
                    alive = false;
                } else {
                    alive = false; // Current asteroid explodes
                }
            }
            
            if (alive) {
                stack.push(ast);
            }
        }
        
        int[] result = new int[stack.size()];
        for (int i = result.length - 1; i >= 0; i--) {
            result[i] = stack.pop();
        }
        
        return result;
   
    }
}