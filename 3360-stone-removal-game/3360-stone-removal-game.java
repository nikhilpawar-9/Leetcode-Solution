class Solution {
    public boolean canAliceWin(int n) {
        int stone = 10;
        boolean flag = true;

        while(n >= stone){
            n -= stone;
            stone--;
            flag = !flag;
        }
        return !flag;
    }
}