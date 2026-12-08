# 2578 — Split With Minimum Sum

- Problem: https://leetcode.com/problems/split-with-minimum-sum/
- Topic: Character arrays, sorting, and building numbers
- LeetCode result: Accepted (learner-reported).
- Solution: Learner's submitted code, formatted for readability.

Convert the number to a character array and sort its digits from smallest to largest. Alternate digits between the two numbers. Multiplying the current number by 10 shifts its digits left before appending the next digit. Return their sum.

Time: O(d log d), where `d` is the number of digits. Extra space: O(d).
