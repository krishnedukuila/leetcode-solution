class Solution {
    public boolean isPowerOfThree(int n) {
        if( n<=0 ){
            return false;
        }
        int divisor = 3;
        int remainder;
        int result = n;

        while(result >  1){
            remainder = result % divisor;
            if( remainder != 0){
                return false;
            }
            result = result / divisor;
        }
        if( result == 1){
            return true;
        }
        else{
            return false;
        }
    }
}