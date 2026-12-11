# 258 — Add Digits

- Problem: https://leetcode.com/problems/add-digits/
- Topic: Nested loops and digit extraction
- LeetCode result: Accepted (learner-reported).
- Solution: Learner's submitted code, formatted for readability.

The outer loop repeats while `num` has at least two digits. The inner loop extracts and adds each digit using `% 10`, removing each digit with `/= 10`. Set `num` to the digit sum and repeat until it is a single digit.

Time: O(d) per digit-summing round; a number's digit count shrinks quickly. Extra space: O(1).
