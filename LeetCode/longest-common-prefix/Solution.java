class Solution {
    public String longestCommonPrefix(String[] strs) {

        if(strs.length == 0) {
            return "";
        }

        int common = strs[0].length() - 1;

        for(int i = 1; i < strs.length; i++) {

            int tempCommon = findCommonPrefix(strs[i-1], strs[i], common);

            if(tempCommon == -1) {
                return "";
            }
            common = tempCommon;

        }

        return strs[0].substring(0, common+1);
    }

    private int findCommonPrefix(String s1, String s2, int beforeMax) {
      

        int maxLength = Math.min(s1.length(), s2.length());
        maxLength = Math.min(maxLength, beforeMax+1);


        for(int i = 0; i < maxLength; i++) {

            if(s1.charAt(i) != s2.charAt(i)) {
                return i-1;
            }

        }

        return maxLength-1;
    }
}
