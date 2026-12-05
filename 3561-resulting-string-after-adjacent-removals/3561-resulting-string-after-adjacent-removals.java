
class Solution {

    public boolean check(char a, char b) {
        int diff = Math.abs(a - b);

        return diff == 1 || diff == 25;
    }

    public String resultingString(String s) {

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (sb.length() > 0 && check(sb.charAt(sb.length() - 1), ch)) {

                sb.deleteCharAt(sb.length() - 1);

            } else {
                sb.append(ch);
            }
        }

        return sb.toString();
    }
}
