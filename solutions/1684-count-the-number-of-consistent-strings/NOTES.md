# 1684 — Count the Number of Consistent Strings

- Problem: https://leetcode.com/problems/count-the-number-of-consistent-strings/
- Topic: Strings, nested loops, boolean arrays, and counting
- LeetCode result: Accepted (learner-reported).
- Solution: Learner's submitted code, formatted for readability.

Mark every allowed letter in a 26-element boolean array. Check each word's letters against that array. If all its letters are allowed, count the word once; otherwise mark it inconsistent and stop checking that word.

Time: O(a + total characters across all words), where `a` is the length of `allowed`. Extra space: O(1), using a fixed 26-element array.
