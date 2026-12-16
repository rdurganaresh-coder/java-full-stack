# Problem: Score of Parentheses
# Approach: Divide and Conquer / Recursion ➠ Stack ➠ Counting Cores ➠ Super Easy
# Source: https://leetcode.com/problems/score-of-parentheses/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0856_ScoreOfParentheses_Approach1:
    def scoreOfParentheses(self, s: str) -> int:
        def F(i: int, j: int) -> int:
            ans = bal = 0
            start = i
            for k in range(start, j):
                bal += 1 if s[k] == '(' else -1
                if bal == 0:
                    if k - start == 1:
                        ans += 1
                    else:
                        ans += 2 * F(start + 1, k)
                    start = k + 1
            return ans

        return F(0, len(s))
