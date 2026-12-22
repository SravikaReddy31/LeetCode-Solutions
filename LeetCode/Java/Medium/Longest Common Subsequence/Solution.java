class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int count = 0;
        int i = 0;
        int j = 0;

        while(i < text1.length() && j < text2.length()) {

            if(text1.charAt(i) == text2.charAt(j)) {
                count++;
                i++;
            }

            j++;
        }

        return count;
    }
}