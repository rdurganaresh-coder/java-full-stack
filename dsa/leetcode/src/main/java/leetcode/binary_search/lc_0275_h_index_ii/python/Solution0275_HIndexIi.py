# Problem: H-Index II
# Approach: Binary Search | Beats 100% | Python3
# Source: https://leetcode.com/problems/h-index-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0275_HIndexIi:
    def hIndex(self, citations: List[int]) -> int:
        n = len(citations)
        left, right = 0, n - 1

        while left <= right:
            mid = (left + right) // 2
            if citations[mid] < n - mid:
                left = mid + 1
            else:
                right = mid - 1

        return n - left
