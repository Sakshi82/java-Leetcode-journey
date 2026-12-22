# 1385 — Find the Distance Value Between Two Arrays

- Problem: https://leetcode.com/problems/find-the-distance-value-between-two-arrays/
- Topic: Nested loops, absolute differences, and flags
- LeetCode result: Accepted (learner-reported).
- Solution: Learner's submitted code, formatted for readability.

For each value in `arr1`, check whether any value in `arr2` is within distance `d`. Stop the inner loop when one is found. Count the value only if no close value exists.

Time: O(n * m), where `n` and `m` are the array lengths. Extra space: O(1).
