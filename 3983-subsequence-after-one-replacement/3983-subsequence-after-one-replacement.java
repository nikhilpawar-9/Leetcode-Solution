class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int a = 0;
        int b = 0;
        int len = s.length();
        for(char ch : t.toCharArray()){
            if(b < len && s.charAt(b) == ch){
                b++;
            }
            b = Math.max(b, a + 1);
            if(a < len && s.charAt(a) == ch){
                a++;
            }
        }
        return b >= len;
    }
}