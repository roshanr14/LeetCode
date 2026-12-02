import java.util.Scanner;
class Solution {
    public boolean isPalindrome(int num){
        String reverse="";
        String a=Integer.toString(num);
        for(int i=a.length()-1;i>=0;i--){
            reverse=reverse+a.charAt(i);
        }
        if(a.equals(reverse)){
            return true;
        }
        else{
            return false;
        }
    }
}
    