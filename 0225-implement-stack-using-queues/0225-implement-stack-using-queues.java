class MyStack {
    Deque<Integer> stack1;
    Deque<Integer> stack2;

    int lastElement = 0;

    public MyStack() {
        stack1 = new ArrayDeque<>();
        stack2 = new ArrayDeque<>();
    }

    public void push(int x) {
        lastElement = x;
        stack1.offer(x);
    }

    public int pop() {
        int size = stack1.size();

        for (int i = 0; i < size - 1; i++) {
            int fElement = stack1.poll();
            stack2.offer(fElement);
            lastElement = fElement;
        }
        int removedElement = stack1.poll();
        Deque temp = stack1;
        stack1 = stack2;
        stack2 = temp;

        return removedElement;
    }

    public int top() {
        return lastElement;
    }

    public boolean empty() {
        return stack1.isEmpty();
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