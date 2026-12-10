# 2160 — Minimum Sum of Four Digit Number After Splitting Digits

- Problem: https://leetcode.com/problems/minimum-sum-of-four-digit-number-after-splitting-digits/
- Topic: Digit extraction, arrays, and sorting
- LeetCode result: Accepted (learner-reported).
- Solution: Learner's submitted code, formatted for readability.

Extract the four digits with `% 10` and `/= 10`, then sort them. Place the two smallest digits in the tens positions and the two larger digits in the ones positions to minimize the sum of the two numbers.

Time: O(1), because the array always contains four digits. Extra space: O(1).
