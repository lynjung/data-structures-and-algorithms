class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length()) return false;

        int[] s1count = new int[26];
        int[] s2count = new int[26];

        for (int i = 0; i < s1.length(); i++) {
            s1count[s1.charAt(i) - 'a']++;
        }

        for (int i = 0; i < s1.length(); i++) {
            s2count[s2.charAt(i) - 'a']++;
        }

        if (Arrays.equals(s1count, s2count)) return true;

        for (int i = s1.length(); i < s2.length(); i++) {
            s2count[s2.charAt(i - s1.length()) - 'a']--;
            s2count[s2.charAt(i) - 'a']++;
            if (Arrays.equals(s1count, s2count)) return true;
        }
        return false;
    }
}