class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> stack = new Stack<>();
        for (int currentAsteroid : asteroids) {
            if (currentAsteroid > 0) {
                stack.push(currentAsteroid);
            } else {
                while (!stack.isEmpty() && stack.peek() > 0 && stack.peek() < -currentAsteroid) {
                    stack.pop();
                }

                if (stack.isEmpty() || stack.peek() < 0) {
                    stack.push(currentAsteroid);
                }

                if (stack.peek() == -currentAsteroid) {
                    stack.pop();
                }
            }
        }

        System.out.println(stack);

        int index = stack.size() - 1;
        int[] result = new int[stack.size()];
        while (!stack.isEmpty()) {
            result[index--] = stack.pop();
        }
        return result;
    }
}
// if (stack.isEmpty()) {
//     stack.push(currentAsteroid);
//     continue;
// }
// if (stack.peek() > 0 && currentAsteroid < 0) {
//     while (!stack.isEmpty() && (Math.abs(stack.peek()) <= Math.abs(currentAsteroid))) {
//         stack.pop();
//     }
//     if (stack.isEmpty()) {
//         stack.push(currentAsteroid);
//     }
// } else {
//     stack.push(currentAsteroid);
// }