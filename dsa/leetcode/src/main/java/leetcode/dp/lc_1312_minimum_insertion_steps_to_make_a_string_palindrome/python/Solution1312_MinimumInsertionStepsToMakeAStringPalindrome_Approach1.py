# Problem: Minimum Insertion Steps to Make a String Palindrome
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/minimum-insertion-steps-to-make-a-string-palindrome/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1312_MinimumInsertionStepsToMakeAStringPalindrome_Approach1:
    def lcs(self, s1: str, s2: str, m: int, n: int, memo: [[int]]) -> int:
        if memo[m][n] != -1:
            return memo[m][n]
        if s1[m - 1] == s2[n - 1]:
            memo[m][n] = 1 + self.lcs(s1, s2, m - 1, n - 1, memo)
            return memo[m][n]
        memo[m][n] = max(
            self.lcs(s1, s2, m - 1, n, memo), self.lcs(s1, s2, m, n - 1, memo)
        )
        return memo[m][n]

    def minInsertions(self, s: str) -> int:
        n = len(s)
        sReverse = s[::-1]
        memo = [[-1] * (n + 1) for _ in range(n + 1)]
        for i in range(n + 1):
            memo[i][0] = 0
            memo[0][i] = 0
        return n - self.lcs(s, sReverse, n, n, memo)
