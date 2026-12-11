class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> stack = new Stack<>();//o(n)
        //o(n)
        for (String op : operations) {
            if (op.equals("C")) {
                stack.pop();
            } else if (op.equals("D")) {
                Integer num = stack.peek();
                stack.push(num * 2);
            } else if (op.equals("+")) {
                Integer topElement = stack.peek();
                Integer SecondTopEl = stack.get(stack.size() - 2);
                stack.push(topElement + SecondTopEl);
            } else {
                stack.push(Integer.parseInt(op));
            }
        }
        //  o(n)
        int sum = 0;
        while (!stack.isEmpty()) {
            sum += stack.pop();
        }
        return sum;
    }
}