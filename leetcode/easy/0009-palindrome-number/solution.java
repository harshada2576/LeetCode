class Solution {
    public boolean isPalindrome(int x) {
       int reversed = 0;
       int n = x;
       while(n > 0){
        int digit = n % 10;
        reversed = reversed * 10 + digit;
        n = n / 10;
       } 
       return reversed == x;
    }
}