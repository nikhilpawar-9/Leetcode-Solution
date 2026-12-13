class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder(s);
        for(int i = 1; i < s.length(); i += 2){
            int pos = sb.charAt(i) - '0';
            char c = sb.charAt(i - 1);
            char ch = (char) ((int) c + pos);
            sb.setCharAt(i, ch);
        }
        return sb.toString();
    }
}