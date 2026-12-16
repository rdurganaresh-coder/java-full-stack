# Problem: Minimum Add to Make Parentheses Valid
# Approach: 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥
# Source: https://leetcode.com/problems/minimum-add-to-make-parentheses-valid/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0921_MinimumAddToMakeParenthesesValid_Approach2:
    def minAddToMakeValid(self, s: str) -> int:
        open = 0
        add = 0
        for c in s:
            if c == '(':
                open += 1
            else:
                if open > 0:
                    open -= 1
                else:
                    add += 1
        return add + open
