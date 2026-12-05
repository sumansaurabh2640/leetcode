
class Solution {
    public String resultingString(String s) {
        StringBuilder stack = new StringBuilder();

        for (char ch : s.toCharArray()) {

            int len = stack.length();

            if (len > 0) {
                char last = stack.charAt(len - 1);

                int diff = Math.abs(ch - last);

                if (diff == 1 || diff == 25) {
                    stack.deleteCharAt(len - 1);
                    continue;
                }
            }

            stack.append(ch);
        }

        return stack.toString();
    }
}
