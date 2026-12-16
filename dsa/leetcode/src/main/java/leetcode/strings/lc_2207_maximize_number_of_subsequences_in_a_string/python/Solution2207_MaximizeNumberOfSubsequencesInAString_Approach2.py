# Problem: Maximize Number of Subsequences in a String
# Approach: Easy Python Solution
# Source: https://leetcode.com/problems/maximize-number-of-subsequences-in-a-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2207_MaximizeNumberOfSubsequencesInAString_Approach2:
    def maximumSubsequenceCount(self, text: str, pattern: str) -> int:
        if pattern[0] == pattern[1]:
            n = text.count(pattern[0])
            return int((n + 1) * (n) / 2)
        n = len(text)
        temp = [0] * n
        for i in range(n - 1 , -1, -1):
            if i == n - 1:
                if text[n - 1] == pattern[1]:
                    temp[n - 1] = 1
                else:
                    temp[n - 1] = 0
            elif text[i] == pattern[1]:
                temp[i] = temp[i + 1] + 1
            else:
                temp[i] = temp[i + 1]
        res = 0
        for i in range(n):
            if text[i] == pattern[0]:
                res += temp[i]
        res += max(text.count(pattern[0]), text.count(pattern[1]))
        return res
