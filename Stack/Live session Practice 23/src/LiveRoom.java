import java.util.Stack;

public class LiveRoom {
    public static void main(String[] args) {
//        int [] arr = {1, 2, 3, 4, 5};
//        for (int i : arr) {
//            System.out.println(i);
//        }

//        Q1: Valid Parentheses
//        System.out.println(isValid("({}[])"));
//        System.out.println(isValid("{{[[{]]}}"));

        //Q2 Simplify Path
//        System.out.println(simplifyPath("/home/"));
//        System.out.println(simplifyPath("/home//foo/"));
//        System.out.println(simplifyPath("/home/.doc//.."));
//        System.out.println(simplifyPath("/h/user//doc/../pic/.../."));

        int [] height = {0,1,0,2,1,0,1,3,2,1,2,1};
        trappingRainWater(height);
    }
//    Q1: Valid Parentheses
    public static boolean isValid(String str) {
        if (str.length() % 2 != 0) {
            return false;
        }

        boolean flag = true;
        Stack<Character> s = new Stack<>();
        for (Character ch : str.toCharArray()) {
            if (ch == '{' || ch == '(' || ch == '[') {
                s.push(ch);
            } else if (ch == '}' && !s.isEmpty()) {
                char top = s.peek();
                if (top == '{' && !s.isEmpty()) {
                    s.pop();
                } else {
                    flag = false;
                    break;
                }
            } else if (ch == ')' && !s.isEmpty()) {
                char top = s.peek();
                if (top == '(' && !s.isEmpty()) {
                    s.pop();
                } else {
                    flag = false;
                    break;
                }
            } else if (ch == ']' && !s.isEmpty()) {
                char top = s.peek();
                if (top == '[' && !s.isEmpty()) {
                    s.pop();
                } else {
                    flag = false;
                    break;
                }
            } else {
                flag = false;
            }
        }
        if (!s.isEmpty()) {
            flag = false;
        }
        return flag;
    }

    public static String simplifyPath(String path) {
        String [] arr = path.split("/");
        String output = "/";
        int i = 0;
        Stack<String> stack = new Stack<>();
        for (String s : arr) {
            if (s.equals("..")) {
                if (!stack.isEmpty()) {
                    stack.pop();
                } else {
                    continue;
                }
            } else if (s.equals(".") || s.isEmpty() || s.equals("/")) {
                continue;
            } else {
                stack.push(s);
            }
        }
        while (!stack.isEmpty()) {
            arr[i++] = stack.pop();
        }
        for (int j = i-1; j >= 0; j--) {
            if (j != 0) {
                output = output + arr[j] + "/";
            } else {
                output = output + arr[j];
            }
        }
        return output;
    }

    //trapping rain water
    public static void trappingRainWater(int [] height) {
        Stack<Integer> leftMax = new Stack<>();
        leftMax.push(height[0]);
        for (int i = 1; i < height.length; i++) {
            int lm = Math.max(leftMax.peek(), height[i]);
            leftMax.push(lm);
        }

        Stack<Integer> rightMax = new Stack<>();
        for (int i = 0; i < height.length; i++) {
            int lm = Math.max(leftMax.peek(), height[i]);
            rightMax.push(lm);
        }

    }

}