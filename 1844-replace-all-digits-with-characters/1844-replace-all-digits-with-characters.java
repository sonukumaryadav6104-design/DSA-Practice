class Solution {
    public String replaceDigits(String s) {

        int n = s.length();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < n; i += 2) {

            char ch = s.charAt(i);
            sb.append(ch);

            if (i + 1 < n) {
                int num = s.charAt(i + 1) - '0';

                char next = (char) (ch + num);
                sb.append(next);
            }
        }

        return sb.toString();
    }
}