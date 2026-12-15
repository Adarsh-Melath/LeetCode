class MyStack {

    Deque<Integer> dq;
    int lastElement;

    public MyStack() {
        dq = new ArrayDeque<>();
    }

    public void push(int x) {
        lastElement = x;
        dq.offer(x);
    }

    public int pop() {
        int lastI = dq.size() - 1;

        for (int i = 0; i < lastI; i++) {
           int firstE=dq.pop();
           dq.offer(firstE);
           lastElement=firstE;
        }
        return dq.pop();
    }

    public int top() {
        return lastElement;
    }

    public boolean empty() {
        return dq.isEmpty();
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