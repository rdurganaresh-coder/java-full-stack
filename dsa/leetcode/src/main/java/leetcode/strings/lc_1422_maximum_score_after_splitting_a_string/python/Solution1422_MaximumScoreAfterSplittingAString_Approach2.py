# Problem: Maximum Score After Splitting a String
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/maximum-score-after-splitting-a-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1422_MaximumScoreAfterSplittingAString_Approach2:
    def maxScore(self, s: str) -> int:
        ones = s.count("1")
        zeros = 0
        ans = 0 

        for i in range(len(s) - 1):
            if s[i] == "1":
                ones -= 1
            else:
                zeros += 1

            ans = max(ans, zeros + ones)

        return ans
