class Solution {
    public String longestValidParentheses(String s) {
        int n = s.length();
        int[] stack = new int[n + 1];
        int top = -1;

        top++;
        stack[top] = -1; 

        int maxLen = 0;
        int start = 0;

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);

            if (ch == '(') {
                top++;
                stack[top] = i;
            } else {
                top--; // pop

                if (top == -1) {
                    top++;
                    stack[top] = i; // new base
                } else {
                    int currentLen = i - stack[top];
                    if (currentLen > maxLen) {
                        maxLen = currentLen;
                        start = stack[top] + 1;
                    }
                }
            }
        }

        String result = s.substring(start, start + maxLen);
        return result;
    }
}
