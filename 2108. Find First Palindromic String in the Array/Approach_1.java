class Solution {
    public String firstPalindrome(String[] words) {
        for(String str : words){
            StringBuilder s = new StringBuilder(str);
            if(str.equals(s.reverse().toString())) return str;
        }
        return "";
    }
}