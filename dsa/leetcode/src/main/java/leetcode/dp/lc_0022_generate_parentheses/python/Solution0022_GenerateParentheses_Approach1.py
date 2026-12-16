# Problem: Generate Parentheses
# Approach: N - 1 Backtracking || Bitmasking + ASCII Tricks || No Precomputation ||  Beats 100%
# Source: https://leetcode.com/problems/generate-parentheses/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0022_GenerateParentheses_Approach1:
    def generateParenthesis(self, n: int) -> list[str]:
        if n == 1: return ["()"]

        n -= 1
        res = []

        def dfs(O, C, s):
            if not O and not C:
                res.append(s + ")")
                return

            if O > 0:
                dfs(O - 1, C, s + "(")

            if C >= O:
                dfs(O, C - 1, s + ")")

        dfs(n, n, "(")

        return res
