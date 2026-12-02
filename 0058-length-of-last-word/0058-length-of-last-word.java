class Solution {
    public int lengthOfLastWord(String s) {
     String[] word=s.split(" ");
     int last=word.length-1;
     return word[last].length();
    }
}