class MinStack {
    int min=Integer.MAX_VALUE;
    Stack<Integer> stack;
    public MinStack() {
        stack=new Stack<>();
    }
    
    public void push(int value) {
        if(value<=min){
            stack.push(min);
            min=value;
        }
        stack.push(value);
    }
    
    public void pop() {
        if(min==stack.pop())min=stack.pop();
    }
    
    public int top() {
        return stack.peek();
    }
    
    public int getMin() {
        return min;
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */

//  Stack<Integer> stack;
//     Deque<Integer> dq;

//     public MinStack() {
//         stack = new Stack<>();
//         dq = new ArrayDeque<>();
//     }

//     public void push(int value) {
//         stack.push(value);

//         while (!dq.isEmpty() && value < dq.peekLast()) {
//             dq.pollLast();
//         }

//         dq.offer(value);
//     }

//     public void pop() {
//         int element = stack.pop();
//         dq.removeFirstOccurrence(element);
//     }

//     public int top() {
//         return stack.peek();
//     }

//     public int getMin() {
//         return ;
//     }