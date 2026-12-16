# Problem: Positions of Large Groups
# Approach: STACK | EASY | 100% | PYTHON3 | JS | C | C++
# Source: https://leetcode.com/problems/positions-of-large-groups/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0830_PositionsOfLargeGroups_Approach2:
    def largeGroupPositions(self, s: str) -> List[List[int]]:
        ans = []
        stack = [s[0]]
        s += "$"

        for i in range(1, len(s)):
            if s[i] != stack[-1] :
                if len(stack) >= 3:
                    ans.append([i-len(stack), i-1])

                stack = []

            stack.append(s[i])

        return ans
