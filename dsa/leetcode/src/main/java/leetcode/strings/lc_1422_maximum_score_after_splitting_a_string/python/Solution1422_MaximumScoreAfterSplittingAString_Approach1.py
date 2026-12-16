# Problem: Maximum Score After Splitting a String
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/maximum-score-after-splitting-a-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1422_MaximumScoreAfterSplittingAString_Approach1:
    def maxScore(self, s: str) -> int:
        ans = 0

        for i in range(len(s) - 1):
            curr = 0
            for j in range(i + 1):
                if s[j] == "0":
                    curr += 1

            for j in range(i + 1, len(s)):
                if s[j] == "1":
                    curr += 1

            ans = max(ans, curr)

        return ans
