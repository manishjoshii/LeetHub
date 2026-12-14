class Solution {
    public String replaceDigits(String s) {
        StringBuilder str = new StringBuilder(s);

        for (int i = 1; i < s.length(); i+=2) {
            int idx = s.charAt(i) - '0';
            char ch = s.charAt(i - 1);

            char toReplace = shift(ch, idx);

            str.setCharAt(i, toReplace);
        }
        return str.toString();
    }

    public char shift(char ch, int idx) {
        return (char) (ch + idx);
    }
}