package interviews;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.regex.Pattern;

public class SafCom {
    public static final int MAX = Integer.MAX_VALUE;
    public static final int MIN = 0;
    private static final Pattern NUMBER = Pattern.compile("\\d+");

    public static void main(String[] args) {
        System.out.println(new SafCom().solution("13 DUP 4 POP 5 DUP + DUP + -"));
    }

    /** Each program starts with an empty stack. Invalid operations and an empty result return -1. */
    public int solution(String program) {
        Deque<Integer> stack = new ArrayDeque<>();
        for (String token : program.strip().split("\\s+")) {
            if (NUMBER.matcher(token).matches()) {
                try {
                    stack.push(Integer.parseInt(token));
                } catch (NumberFormatException outOfRange) {
                    return -1;
                }
                continue;
            }
            if (stack.isEmpty()) {
                return -1;
            }
            switch (token) {
                case "POP" -> stack.pop();
                case "DUP" -> stack.push(stack.peek());
                case "+", "-" -> {
                    if (stack.size() < 2) {
                        return -1;
                    }
                    // Subtraction uses the top value first. Widen before adding to detect overflow.
                    long top = stack.pop();
                    long next = stack.pop();
                    long result = token.equals("+") ? top + next : top - next;
                    if (result < MIN || result > MAX) {
                        return -1;
                    }
                    stack.push((int) result);
                }
                default -> {
                    return -1;
                }
            }
        }
        return stack.isEmpty() ? -1 : stack.peek();
    }
}
