class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;

        int result[] = new int[n - k + 1];
        int resultIndex = 0;
        Deque<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            //out of range checking
            if (!queue.isEmpty() && queue.peek() < i - k + 1) {
                queue.poll();
            }

            while (!queue.isEmpty() && nums[i] >= nums[queue.peekLast()]) {
                queue.pollLast();
            }

            queue.offer(i);
            if (i >= k - 1) {
                result[resultIndex++] = nums[queue.peek()];
            }
        }
        return result;
    }
}