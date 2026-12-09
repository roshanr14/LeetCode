class Solution {
    public int countMonobit(int n) {
        int num=1;
        int count=1;
        while(num<=n){
            num=num*2+1;
            count++;
        }
        return count;
    }
}