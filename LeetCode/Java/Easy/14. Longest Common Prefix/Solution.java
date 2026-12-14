class Solution {
    public String longestCommonPrefix(String[] s1) {
        String s2 = s1[0];
        for(int i=1; i<s1.length; i++) {
            while(s1[i].indexOf(s2) != 0) {
                s2 = s2.substring(0, s2.length()-1);
            }
            if(s2.isEmpty()) {
                return "";
            }
        }
        return s2;
    }
}