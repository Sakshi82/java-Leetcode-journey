class Solution {
    public int countConsistentStrings(String allowed, String[] words) {
        boolean[] allowedLetters = new boolean[26];
        for (int i = 0; i < allowed.length(); i++) {
            int index = allowed.charAt(i) - 'a';
            allowedLetters[index] = true;
        }
        int count = 0;
        for (String word : words) {
            boolean consistent = true;
            for (int i = 0; i < word.length(); i++) {
                int index = word.charAt(i) - 'a';
                if (!allowedLetters[index]) {
                    consistent = false;
                    break;
                }
            }
            if (consistent) {
                count++;
            }
        }
        return count;
    }
}
