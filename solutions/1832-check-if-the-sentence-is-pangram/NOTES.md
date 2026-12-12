# 1832 — Check if the Sentence Is Pangram

- Problem: https://leetcode.com/problems/check-if-the-sentence-is-pangram/
- Topic: Strings, boolean arrays, and character indexes
- LeetCode result: Accepted (learner-reported).
- Solution: Learner's submitted code, formatted for readability.

Use a boolean array with one slot for each lowercase letter. Map each character to an index with `current - 'a'` and mark it as seen. Then check all 26 slots: if any is false, the sentence is not a pangram; otherwise, it is.

Time: O(n), where `n` is the sentence length. Extra space: O(1), using a fixed 26-element array.
