# Problem: Last Substring in Lexicographical Order
# Approach: Explained for 5 years olds. O(n) time and O(1) space
# Source: https://leetcode.com/problems/last-substring-in-lexicographical-order/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1163_LastSubstringInLexicographicalOrder_Approach2:
    def lastSubstring(self, s: str) -> str:
        i, j, k = 0, 1, 0

        while j + k < len(s):
            if s[i+k] == s[j+k]:
                k += 1
                continue
            elif s[i+k] > s[j+k]:
                j = j + k + 1
            else:
                i = max(i + k + 1, j)
                j = i + 1
            k = 0
        return s[i:]
