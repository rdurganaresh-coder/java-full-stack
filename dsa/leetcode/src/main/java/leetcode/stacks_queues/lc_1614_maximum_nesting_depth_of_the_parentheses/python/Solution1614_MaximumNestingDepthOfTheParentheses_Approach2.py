# Problem: Maximum Nesting Depth of the Parentheses
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/maximum-nesting-depth-of-the-parentheses/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1614_MaximumNestingDepthOfTheParentheses_Approach2:
    def maxDepth(self, s: str) -> int:
        ans, openBrackets = 0, 0
        for c in s:
            if c == '(':
                openBrackets += 1
            elif c == ')':
                openBrackets -= 1
            ans = max(ans, openBrackets)
        return ans
