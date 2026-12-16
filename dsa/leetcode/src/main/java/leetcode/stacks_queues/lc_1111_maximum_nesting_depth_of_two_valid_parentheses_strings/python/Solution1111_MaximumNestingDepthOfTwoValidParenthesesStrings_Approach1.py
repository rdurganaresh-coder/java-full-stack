# Problem: Maximum Nesting Depth of Two Valid Parentheses Strings
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/maximum-nesting-depth-of-two-valid-parentheses-strings/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1111_MaximumNestingDepthOfTwoValidParenthesesStrings_Approach1:
    def maxDepthAfterSplit(self, seq: str) -> List[int]:
        ans = []
        d = 0
        for c in seq:
            if c == "(":
                d += 1
                ans.append(d % 2)
            if c == ")":
                ans.append(d % 2)
                d -= 1
        return ans
