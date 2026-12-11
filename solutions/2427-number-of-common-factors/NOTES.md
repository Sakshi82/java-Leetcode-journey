# 2427 — Number of Common Factors

- Problem: https://leetcode.com/problems/number-of-common-factors/
- Topic: Loops, divisibility, and counting
- LeetCode result: Accepted (learner-reported).
- Solution: Learner's submitted code, formatted for readability.

Check each possible factor from 1 through the smaller of `a` and `b`. If both `a % i` and `b % i` are zero, `i` divides both numbers, so increment the count.

Time: O(min(a, b)). Extra space: O(1).
