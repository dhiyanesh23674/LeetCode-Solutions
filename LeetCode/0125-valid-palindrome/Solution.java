import java.util.Arrays;

class Solution {
    public boolean isPalindrome(String s) {
        s = s.toUpperCase();
        int n = s.length();
        char[] raw = s.toCharArray();
        char[] filtered = new char[n];
        int index = 0;

        for (int i = 0; i < n; i++) {
            if ((raw[i] >= 'A' && raw[i] <= 'Z')|| (raw[i]>='0'&&raw[i]<='9')) {
                filtered[index] = raw[i];
                index++;
            }
        }

        char[] new1 = new char[index];
        char[] new2 = new char[index];
        for (int i = 0; i < index; i++) {
            new1[i] = filtered[i];
            new2[i] = filtered[index - 1 - i];
        }

        if (Arrays.equals(new1, new2)) {
            return true;
        } else {
            return false;
        }
    }
}