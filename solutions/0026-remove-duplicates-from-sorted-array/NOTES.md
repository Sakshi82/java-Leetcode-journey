# 26 — Remove Duplicates from Sorted Array

- Problem: https://leetcode.com/problems/remove-duplicates-from-sorted-array/
- Topic: Two pointers and modifying an array in place
- LeetCode result: Accepted (learner-reported).
- Solution: Learner's submitted code, formatted for readability.

The first value is already unique. Scan from index 1 with `i` and use `k` as the next position for a unique value. When the current value differs from the previous one, write it at `nums[k]` and increase `k`. Return the number of unique values.

Time: O(n). Extra space: O(1).
