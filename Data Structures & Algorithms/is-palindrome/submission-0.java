class Solution {
    public boolean isPalindrome(String s) {
        String newS = s.toLowerCase().replaceAll("[^a-zA-Z0-9]", "");

        int start = 0;
        int end = newS.length() - 1;

        while (end >= start) {
            if (newS.charAt(end) == newS.charAt(start)) {
                start++;
                end--;
                continue;
            } else {
                break;
            }
        }

        if (end <= start) {
            return true;
        }

        return false;
    }
}
