# Problem: Remove Outermost Parentheses
# Approach:  [Beats 100%🔥] | Without Stack🚀 | Java, Python, C++, JavaScript
# Source: https://leetcode.com/problems/remove-outermost-parentheses/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1021_RemoveOutermostParentheses_Approach3:
    def removeOuterParentheses(self, s: str) -> str:
        res = []
        balance = 0
        start = 0

        for i, ch in enumerate(s):
            if ch == '(':
                balance += 1
            else:
                balance -= 1
            if balance == 0:
                res.append(s[start + 1:i])
                start = i + 1
        return ''.join(res)
