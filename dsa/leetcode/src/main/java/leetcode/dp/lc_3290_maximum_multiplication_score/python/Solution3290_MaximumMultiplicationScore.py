# Problem: Maximum Multiplication Score
# Approach: Python3 || 8 lines, dp  || T/S: 99% / 72%
# Source: https://leetcode.com/problems/maximum-multiplication-score/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3290_MaximumMultiplicationScore:
    def maxScore(self, a: List[int], b: List[int]) -> int:

        dp0 = dp1 = dp2 = dp3 = -inf
        a0, a1, a2, a3 = a

        for b_element in b:
            dp3 = max(dp3, dp2 + a3 * b_element)
            dp2 = max(dp2, dp1 + a2 * b_element)
            dp1 = max(dp1, dp0 + a1 * b_element)
            dp0 = max(dp0,       a0 * b_element)

        return dp3
