class Solution {
    public boolean isPalindrome(int x) {
        int check = 0;
        int n = x;
        while(n>0){
            int last = n%10;
            check =check*10 + last;
             n = n/10;

        }
        if(check == x){
            return true;
        }
        return false;
    }
}