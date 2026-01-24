package Strivers.BasicJavaString;

import java.util.Stack;

public class RemoveOuterParathesis {
    public static void main(String[] args) {
        String s = "(()())(())";
        System.out.println(removeOuterParentheses(s));
    }

    private static String removeOuterParentheses(String s) {
        
        if (s.length() <= 0)
            return s;

        String result = "";
        String prim = "";
        int countl = 0;
        int countr = 0;
        int start = 0;
        int pointer = 0;
        char left = '(';
        char right = ')';
        char[] p = s.toCharArray();

        while (start < s.length()) {
            if (p[start] == left) {
                System.out.println("left parathesis found at index " + start);
                countl++;
            }
            if (p[start] == right) {
                System.out.println("right parathesis found at index " + start);
                countr++;
            }

            if (countl == countr) {
                // found primitive
                if (countl == 1) {
                    System.out.println("countl is 1");
                    prim += "";
                } else {
                    for (int i = pointer + 1; i < start; i++) {
                        System.out.println("index" + i + " char " + s.charAt(i));
                        prim += s.charAt(i);
                        System.out.println("prim" + prim);
                    }
                }
                result += prim;
                System.out.println("result " + result);
                prim = "";
                pointer = start + 1;
                countl = 0;
                countr = 0;
            }
            start++;

        }

        return result;
    }
}
