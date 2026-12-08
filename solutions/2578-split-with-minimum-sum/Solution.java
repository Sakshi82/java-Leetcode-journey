import java.util.Arrays;

class Solution {
    public int splitNum(int num) {
        char[] digits = String.valueOf(num).toCharArray();
        Arrays.sort(digits);
        int first = 0;
        int second = 0;
        for (int i = 0; i < digits.length; i++) {
            int digit = digits[i] - '0';
            if (i % 2 == 0) {
                first = first * 10 + digit;
            } else {
                second = second * 10 + digit;
            }
        }
        return first + second;
    }
}
