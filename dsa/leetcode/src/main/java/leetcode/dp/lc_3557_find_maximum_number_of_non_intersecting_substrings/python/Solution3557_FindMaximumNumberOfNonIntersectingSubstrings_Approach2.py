# Problem: Find Maximum Number of Non Intersecting Substrings
# Approach: Greedy O(n) Time O(1) Space No DP | C++, Python , Java
# Source: https://leetcode.com/problems/find-maximum-number-of-non-intersecting-substrings/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3557_FindMaximumNumberOfNonIntersectingSubstrings_Approach2:
    def maxSubstrings(self, word: str) -> int:
        last = [0] * 26
        n = len(word)
        res = mask = 0
        for i in range(n):
            c = ord(word[i]) - ord('a')
            if (mask & (1 << c)) == 0:
                last[c] = i
                mask |= (1 << c)
            elif i - last[c] + 1 >= 4:
                res += 1
                mask = 0
        return res
