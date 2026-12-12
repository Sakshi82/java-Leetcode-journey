class Solution {
    public char repeatedCharacter(String s) {
        boolean[] seen = new boolean[26];
        for (int i = 0; i < s.length(); i++) {
            char current = s.charAt(i);
            int index = current - 'a';
            if (seen[index]) {
                return current;
            } else {
                seen[index] = true;
            }
        }
        return 'a';
    }
}
