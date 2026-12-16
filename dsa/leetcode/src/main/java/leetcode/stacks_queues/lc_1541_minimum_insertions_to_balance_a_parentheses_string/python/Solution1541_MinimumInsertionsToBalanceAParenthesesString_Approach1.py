# Problem: Minimum Insertions to Balance a Parentheses String
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/minimum-insertions-to-balance-a-parentheses-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1541_MinimumInsertionsToBalanceAParenthesesString_Approach1:
    def minInsertions(self, s: str) -> int:
        length = len(s)
        insertions = left_count = index = 0

        while index < length:
            if s[index] == "(":
                left_count += 1
                index += 1
            else:
                if left_count > 0:
                    left_count -= 1
                else:
                    insertions += 1
                if index < length - 1 and s[index + 1] == ")":
                    index += 2
                else:
                    insertions += 1
                    index += 1

        insertions += left_count * 2
        return insertions
