class Solution {
    public boolean isPalindrome(String str) {
        char[] s = str.toCharArray();
        int n = s.length - 1, i = 0;
        while (i < n) {
            if (s[i] == ' ' || s[i] < 'A' || (s[i] > 'Z' && s[i] < 'a') || s[i] > 'z') {
                if (!(s[i] >= '0' && s[i] <= '9')) {
                    i++;
                    continue;
                }
            }
            if (s[n] == ' ' || s[n] < 'A' || (s[n] > 'Z' && s[n] < 'a') || s[n] > 'z') {
                if (!(s[n] >= '0' && s[n] <= '9')) {
                    n--;
                    continue;
                }
            }
            if (s[i] >= 'a') s[i] -= 32;
            if (s[n] >= 'a') s[n] -= 32;
            if (s[i] != s[n]) return false;
            i++;
            n--;
        }
        return true;
    }
}