# Problem: Remove Outermost Parentheses
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/remove-outermost-parentheses/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1021_RemoveOutermostParentheses_Approach1:
    def removeOuterParentheses(self, s: str) -> str:
        res, stack = [], []
        for c in s:
            if c == ")":
                stack.pop()
            if stack:
                res.append(c)
            if c == "(":
                stack.append(c)
        return "".join(res)
