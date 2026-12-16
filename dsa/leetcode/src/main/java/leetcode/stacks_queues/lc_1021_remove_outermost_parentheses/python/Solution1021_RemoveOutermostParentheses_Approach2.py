# Problem: Remove Outermost Parentheses
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/remove-outermost-parentheses/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1021_RemoveOutermostParentheses_Approach2:
    def removeOuterParentheses(self, s: str) -> str:
        res, level = [], 0
        for c in s:
            if c == ")":
                level -= 1
            if level > 0:
                res.append(c)
            if c == "(":
                level += 1
        return "".join(res)
