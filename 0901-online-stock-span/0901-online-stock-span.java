class StockSpanner {
    List<Integer> list;

    public StockSpanner() {
        list = new ArrayList<>();
    }

    public int next(int currentPrice) {
        int count = 1;
        for (int i = list.size() - 1; i >= 0; i--) {
            if (list.get(i) <= currentPrice) {
                count++;
            } else {
                break;
            }
        }
        list.add(currentPrice);
        return count;
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */