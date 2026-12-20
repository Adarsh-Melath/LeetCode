class MyStack {
    int lastElement;
    Deque<Integer> dq;

    public MyStack() {
        dq = new ArrayDeque<>();
    }

    public void push(int x) {
        dq.offer(x);
        lastElement=x;
    }

    public int pop() {
        int dqSize=dq.size();
        for(int i=0;i<dqSize-1;i++){
            int firstElement=dq.poll();
            dq.offer(firstElement);
            lastElement=firstElement;
        }
        
        return dq.poll();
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