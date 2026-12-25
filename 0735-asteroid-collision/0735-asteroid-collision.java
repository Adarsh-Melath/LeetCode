class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> stack = new Stack<>();
        for (int asteroid : asteroids) {
            if (asteroid > 0) {
                stack.push(asteroid);
            } else {
                while (!stack.isEmpty() && stack.peek()>0&&stack.peek() < -asteroid) {
                    stack.pop();
                }

                if (stack.isEmpty() || stack.peek() < 0) {
                    stack.push(asteroid);
                }

                if (stack.peek() == -asteroid) {
                    stack.pop();
                }
            }
        }
        int size = stack.size();
        int result[] = new int[size];
        for (int index = size - 1; index >= 0; index--) {
            result[index] = stack.pop();
        }
        return result;
    }
}