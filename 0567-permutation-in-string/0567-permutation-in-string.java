
class Solution {
    public boolean checkInclusion(String s1, String s2) {

        int n = s1.length();
        int m = s2.length();

        if (n > m) {
            return false;
        }

        int[] s1Freq = new int[26];
        int[] s2Freq = new int[26];

        // Store frequency of s1 and first window of s2
        for (int i = 0; i < n; i++) {
            s1Freq[s1.charAt(i) - 'a']++;
            s2Freq[s2.charAt(i) - 'a']++;
        }

        // Check first window
        if (matches(s1Freq, s2Freq)) {
            return true;
        }

        // Sliding Window
        for (int right = n; right < m; right++) {

            // Add new character
            s2Freq[s2.charAt(right) - 'a']++;

            // Remove outgoing character
            s2Freq[s2.charAt(right - n) - 'a']--;

            if (matches(s1Freq, s2Freq)) {
                return true;
            }
        }

        return false;
    }

    private boolean matches(int[] a, int[] b) {

        for (int i = 0; i < 26; i++) {
            if (a[i] != b[i]) {
                return false;
            }
        }

        return true;
    }
}
