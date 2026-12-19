class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int idx = 0;
        for (String w : words) {
            if (!s.startsWith(w, idx)) {
                return false;
            }
            idx += w.length();
            if (idx == s.length()) {
                return true;
            }
        }
        return false;
    }
}