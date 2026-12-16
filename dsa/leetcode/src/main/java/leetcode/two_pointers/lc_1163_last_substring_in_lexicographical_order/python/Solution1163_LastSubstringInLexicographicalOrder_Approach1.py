# Problem: Last Substring in Lexicographical Order
# Approach: Guaranteed Understanding || Most Easy Way to know how Algo Came Up || illustration + Video
# Source: https://leetcode.com/problems/last-substring-in-lexicographical-order/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1163_LastSubstringInLexicographicalOrder_Approach1:
    def lastSubstring(self, s: str) -> str:
        i, j, k = 0, 1, 0

        while j + k < len(s):
            if s[i + k] == s[j + k]:
                k += 1
            elif s[i + k] > s[j + k]:
                j = j + k + 1
                k = 0
            else:
                if i + k + 1 > j:
                    i = j + k - 1
                else:
                    i = j
                j = i + 1
                k = 0

        return s[i:]
