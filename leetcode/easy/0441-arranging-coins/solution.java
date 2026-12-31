class Solution {
    public int arrangeCoins(int n) {
        int num = n;
       int rows = 0;
       int sum = 0;
       int i = 1;
       while(sum <= num && n >= i){
        sum = sum + i;
        n = n - i;
        rows = rows + 1;
        i = i + 1;
       } 
       return rows ;
    }
}