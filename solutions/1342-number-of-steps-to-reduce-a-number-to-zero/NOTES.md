# 1342 — Number of Steps to Reduce a Number to Zero

- Problem: https://leetcode.com/problems/number-of-steps-to-reduce-a-number-to-zero/
- Topic: While loops, if/else, and even/odd checks
- LeetCode result: Accepted (learner-reported).
- Solution: Learner's submitted code, formatted for readability.

Repeat while `num` is greater than zero. If it is even (`num % 2 == 0`), divide it by 2; otherwise subtract 1. Count each operation and return the count.

Time: O(log n) for the divisions, with at most one subtract step between divisions. Extra space: O(1).
