class Solution {
    public boolean isPerfectSquare(int num) {
        if (num==1){
            return true;
        }
        for(int i=2;(long)i*i<=num;i++){
            if(i*i==num){
                return true;
            }
        }
        return false;
    }
}