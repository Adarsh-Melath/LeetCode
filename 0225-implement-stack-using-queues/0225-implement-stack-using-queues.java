class MyStack {
    Deque<Integer> stack;

    int lastElement = 0;

    public MyStack() {
        stack = new ArrayDeque<>();
    }

    public void push(int x) {
        lastElement = x;
        stack.offer(x);
    }

    public int pop() {
        int size = stack.size();

        for (int i = 0; i < size - 1; i++) {
            int fElement = stack.poll();
            stack.offer(fElement);
            lastElement = fElement;
        }

        return stack.poll();
    }

    public int top() {
        return lastElement;
    }

    public boolean empty() {
        return stack.isEmpty();
    }
}

/**
 * Your MyStack object will be instantiated and called as such:
 * MyStack obj = new MyStack();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.top();
 * boolean param_4 = obj.empty();
 */