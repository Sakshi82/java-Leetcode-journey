# 2535 — Difference Between Element Sum and Digit Sum of an Array

- Problem: https://leetcode.com/problems/difference-between-element-sum-and-digit-sum-of-an-array/
- Topic: Array traversal, digit extraction, and absolute difference
- LeetCode result: Accepted (learner-reported).
- Solution: Learner's submitted code, formatted for readability.

Add each array value to `elementSum`. Use a copy named `number` to extract each digit with `% 10` and remove it with `/= 10`, adding digits to `digitSum`. Return the absolute difference between the sums.

Time: O(n * d), where `n` is the array length and `d` is the maximum number of digits in a value. Extra space: O(1).
