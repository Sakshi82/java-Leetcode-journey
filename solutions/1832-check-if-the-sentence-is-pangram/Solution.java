class Solution {
    public boolean checkIfPangram(String sentence) {
        boolean[] seen = new boolean[26];
        for (int i = 0; i < sentence.length(); i++) {
            char current = sentence.charAt(i);
            int index = current - 'a';
            seen[index] = true;
        }
        for (int i = 0; i < 26; i++) {
            if (!seen[i]) {
                return false;
            }
        }
        return true;
    }
}
