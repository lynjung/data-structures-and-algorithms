class Solution {
    public boolean isPalindrome(String s) {
        String stripped = s.replaceAll("[^a-zA-Z0-9]", "");
        String lower = stripped.toLowerCase();

        int left = 0;
        int right = lower.length() - 1;

        while (left < right) {
            if (lower.charAt(left) != lower.charAt(right)) {
                return false;
            }
            left++;
            right--;
            }
        return true;
    }
}