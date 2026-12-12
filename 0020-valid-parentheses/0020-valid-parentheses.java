class Solution {
    public boolean isValid(String s) {
        Map<Character, Character> kv = new HashMap<>();
        kv.put(']', '[');
        kv.put('}', '{');
        kv.put(')', '(');
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (!stack.isEmpty() && kv.containsKey(ch)) {
                char topV = stack.pop();
                if (kv.get(ch) != topV)
                    return false;
            } else {
                stack.push(ch);
            }
        }

        return stack.isEmpty();
    }
}