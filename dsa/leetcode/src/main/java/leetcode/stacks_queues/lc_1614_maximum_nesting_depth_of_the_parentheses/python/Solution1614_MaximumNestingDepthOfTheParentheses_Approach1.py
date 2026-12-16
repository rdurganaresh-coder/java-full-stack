# Problem: Maximum Nesting Depth of the Parentheses
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/maximum-nesting-depth-of-the-parentheses/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1614_MaximumNestingDepthOfTheParentheses_Approach1:
    def maxDepth(self, s: str) -> int:
        ans, st = 0, []
        for c in s:
            if c == '(':
                st.append(c)
            elif c == ')':
                st.pop()
            ans = max(ans, len(st))
        return ans
