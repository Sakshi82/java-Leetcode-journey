# 2351 — First Letter to Appear Twice

- Problem: https://leetcode.com/problems/first-letter-to-appear-twice/
- Topic: Strings, boolean arrays, and character indexes
- LeetCode result: Accepted (learner-reported).
- Solution: Learner's submitted code, formatted for readability.

Scan the string from left to right. Map each lowercase letter to an index from 0 to 25 using `current - 'a'`. If its `seen` slot is already true, return the letter; otherwise, mark it as seen. The problem guarantees a repeated letter, so the final return is only a fallback.

Time: O(n). Extra space: O(1), using a fixed 26-element array.
