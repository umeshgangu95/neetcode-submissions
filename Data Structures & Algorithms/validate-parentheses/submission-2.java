class Solution {
    public boolean isValid(String s) {
        char one = '[';
        char two = ']';
        char three = '(';
        char four = ')';
        char five = '{';
        char six = '}';
        Deque<Character> stack = new ArrayDeque<>();
        char[] cs = s.toCharArray();
        for (char c : cs) {
            if (c == one) {
                stack.push(two);
            } else if (c == three) {
                stack.push(four);
            } else if (c == five) {
                stack.push(six);
            } else if (stack.isEmpty() || c != stack.pop()) {
                return false;
            }
        }

        return stack.isEmpty();
    }
}
