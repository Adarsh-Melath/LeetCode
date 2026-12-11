class Solution {
    public int calPoints(String[] operations) {
        Stack<String> stack = new Stack<>();

        for (String op : operations) {
            System.out.println(op);
            if (!stack.isEmpty() && op.equals("C")) {
                stack.pop();
            } else if (!stack.isEmpty() && op.equals("D")) {
                String num = stack.peek();
                System.out.println(String.valueOf(2 * Integer.valueOf(num)));
                stack.push(String.valueOf(2 * Integer.valueOf(num)));
            } else if (stack.size() >= 2 && op.equals("+")) {
                String removedNum = stack.pop();
                String currentTop = stack.peek();

                stack.push(removedNum);
                stack.push(String.valueOf(Integer.valueOf(removedNum) + Integer.valueOf(currentTop)));
            } else if (isNumeric(op)) {
                stack.push(op);
            }
        }

        int sum = 0;
        for (String number : stack) {
            sum += Integer.valueOf(number);
        }
        return sum;
    }

    public static boolean isNumeric(String number) {
        if (number == null) {
            return false;
        }
        return number.matches("-?\\d+(\\.\\d+)?");
    }
}