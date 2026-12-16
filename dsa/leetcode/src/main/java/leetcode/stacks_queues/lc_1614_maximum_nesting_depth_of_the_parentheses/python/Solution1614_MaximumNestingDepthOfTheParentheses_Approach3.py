# Problem: Maximum Nesting Depth of the Parentheses
# Approach: 😼 Easier than you think: O(n); Beginner Friendly
# Source: https://leetcode.com/problems/maximum-nesting-depth-of-the-parentheses/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1614_MaximumNestingDepthOfTheParentheses_Approach3:
    def maxDepth(self, s):
        depth = 0
        r = 0
        for c in s:
            if c == ')':
                depth -= 1
                continue
            # Digits and operators
            if c != '(':
                continue
            depth += 1
            # New max only possible after '('
            if depth > r:
                r = depth
        return r
