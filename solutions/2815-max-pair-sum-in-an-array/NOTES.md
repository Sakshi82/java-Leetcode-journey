# 2815 — Max Pair Sum in an Array

- Problem: https://leetcode.com/problems/max-pair-sum-in-an-array/
- Topic: Nested loops, helper methods, digit extraction, and maximum tracking
- LeetCode result: Accepted (learner-reported).
- Solution: Learner's submitted code, formatted for readability.

Check every pair of different indices. The `largestDigit` helper extracts each number's digits and returns its greatest digit. When two numbers share the same greatest digit, consider their sum and keep the largest valid sum. Start `bestSum` at `-1` for the case where no pair qualifies.

Time: O(n² * d), where `n` is the array length and `d` is the maximum number of digits in a value. Extra space: O(1).
