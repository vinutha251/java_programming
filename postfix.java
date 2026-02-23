import java.util.Stack;

public class postfix {

    public static int evaluatePostfix(String exp) {
        Stack<Integer> stack = new Stack<>();

        String[] tokens = exp.split(" ");

        for (String token : tokens) {

            // If operand (number)
            if (!isOperator(token)) {
                stack.push(Integer.parseInt(token));
            }
            // If operator
            else {
                int b = stack.pop();
                int a = stack.pop();

                switch (token) {
                    case "+":
                        stack.push(a + b);
                        break;
                    case "-":
                        stack.push(a - b);
                        break;
                    case "*":
                        stack.push(a * b);
                        break;
                    case "/":
                        stack.push(a / b);
                        break;
                }
            }
        }
        return stack.pop();
    }

    private static boolean isOperator(String s) {
        return s.equals("+") || s.equals("-") ||
               s.equals("*") || s.equals("/");
    }

    public static void main(String[] args) {
        String exp = "12 3 4 * + 6 -";
        System.out.println("Result: " + evaluatePostfix(exp));
    }
}
