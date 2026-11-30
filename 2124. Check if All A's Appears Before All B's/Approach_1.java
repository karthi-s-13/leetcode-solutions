class Solution {
    public boolean checkString(String s) {
        int n = s.length();
        //int count = 0;
        for(int i=0;i<n-1;i++){
            if((s.charAt(i)-'0') > (s.charAt(i+1)-'0')) return false;
        }
        return true;
    }
}