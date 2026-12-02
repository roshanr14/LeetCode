class Solution {
    public boolean isPalindrome(String s) {
        String a=s.toLowerCase().replaceAll("[^a-z0-9]","");
        String reverse="";
            for(int i=a.length()-1;i>=0;i--){
                 reverse=reverse+a.charAt(i);
            }
            return reverse.equals(a);
    }
}