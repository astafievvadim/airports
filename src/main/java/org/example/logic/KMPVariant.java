package org.example.logic;

public class KMPVariant {
    public static boolean isPrefix(String text, String prefix) {
        int[] lps = buildLPS(prefix);
        int i = 0, j = 0;

        while (i < text.length()) {
            if (text.charAt(i) == prefix.charAt(j)) {
                i++; j++;
                if (j == prefix.length()) return true;
            } else {
                if (j != 0) {
                    j = lps[j - 1];
                } else {
                    return false; // Mismatch at start: not a prefix
                }
            }
        }
        return false;
    }

    private static int[] buildLPS(String pattern) {
        int[] lps = new int[pattern.length()];
        int len = 0;
        int i = 1;

        while (i < pattern.length()) {
            if (pattern.charAt(i) == pattern.charAt(len)) {
                lps[i++] = ++len;
            } else {
                if (len != 0) {
                    len = lps[len - 1];
                } else {
                    lps[i++] = 0;
                }
            }
        }
        return lps;
    }
}

