class Solution {
    public boolean isPerfectSquare(int num) {
       int left = 1;
       int right = num / 2;
       while(left <= right ){
        int mid = left + (right - left) / 2;
        if(mid * mid == num)
            return true;
        else if(mid * mid < num)
            left = mid + 1;
        else 
            right = mid ;
       } 
       return false;
    }
}