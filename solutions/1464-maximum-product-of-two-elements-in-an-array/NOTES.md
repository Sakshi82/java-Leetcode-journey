# 1464 — Maximum Product of Two Elements in an Array

- Problem: https://leetcode.com/problems/maximum-product-of-two-elements-in-an-array/
- Topic: Nested loops and maximum tracking
- LeetCode result: Accepted (learner-reported).
- Solution: Learner's submitted code, formatted for readability.

Use nested loops to check each pair of different indexes. Calculate `(nums[i] - 1) * (nums[j] - 1)` for each pair and keep the largest product in `best`.

Time: O(n²). Extra space: O(1).
