
class Solution {

    public String helper(String str1, String str2) {
        String str = "";
        int a = 0;
        int b = 0;

        while (a < str1.length() && b < str2.length()) {
            if (str1.charAt(a) == str2.charAt(b)) {
                str = str + str1.charAt(a);
            } else {
                break;
            }

            a++;
            b++;
        }

        return str;
    }

    public String longestCommonPrefix(String[] strs) {

        if (strs.length == 0) return "";
        if (strs.length == 1) return strs[0];

        String str = strs[0];

        for (int i = 1; i < strs.length; i++) {

            str = helper(str, strs[i]);

            if (str.isEmpty()) {
                return "";
            }
        }

        return str;
    }
}
