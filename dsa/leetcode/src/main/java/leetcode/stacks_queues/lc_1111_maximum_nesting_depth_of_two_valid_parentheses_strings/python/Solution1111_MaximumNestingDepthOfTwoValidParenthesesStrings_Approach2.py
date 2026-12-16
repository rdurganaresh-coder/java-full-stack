# Problem: Maximum Nesting Depth of Two Valid Parentheses Strings
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/maximum-nesting-depth-of-two-valid-parentheses-strings/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1111_MaximumNestingDepthOfTwoValidParenthesesStrings_Approach2:
    def maxDepthAfterSplit(self, seq: str) -> List[int]:
        ans = list()
        for i, ch in enumerate(seq):
            if ch == "(":
                ans.append(i % 2)
            else:
                ans.append(1 - i % 2)
            # The above code can also be abbreviated to
            # ans.append((i & 1) ^ (ch == '('))
            # C++ and JavaScript code provide direct shorthand methods.
        return ans
