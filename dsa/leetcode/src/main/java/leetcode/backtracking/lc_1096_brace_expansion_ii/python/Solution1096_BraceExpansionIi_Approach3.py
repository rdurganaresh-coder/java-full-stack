# Problem: Brace Expansion II
# Approach: ᯓ★ Trust me it's not Hard! • Master DFS with Diagram ⚡︎ • Easy Explanation!✈︎
# Source: https://leetcode.com/problems/brace-expansion-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1096_BraceExpansionIi_Approach3:
    def braceExpansionII(self, expression):
        ans = set()

        def dfs(s):
            r = s.find('}')

            # No braces left
            if r == -1:
                ans.add(s)
                return

            # Find matching '{'
            l = s.rfind('{', 0, r)

            left = s[:l]
            right = s[r + 1:]

            # Content inside { }
            inside = s[l + 1:r]

            for part in inside.split(','):
                dfs(left + part + right)

        dfs(expression)
        return sorted(ans)
