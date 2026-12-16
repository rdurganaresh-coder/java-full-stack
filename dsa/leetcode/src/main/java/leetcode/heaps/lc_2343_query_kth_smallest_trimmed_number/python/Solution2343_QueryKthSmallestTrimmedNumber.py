# Problem: Query Kth Smallest Trimmed Number
# Approach: Simple Python Solution - Beats 100%
# Source: https://leetcode.com/problems/query-kth-smallest-trimmed-number/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2343_QueryKthSmallestTrimmedNumber:
    def smallestTrimmedNumbers(self, nums: list[str], queries: list[list[int]]) -> list[int]:
        answer = []
        for k, trim in queries:
            trimmed = [(num[-trim:], i) for i, num in enumerate(nums)]
            trimmed.sort(key=lambda x: (x[0], x[1]))
            answer.append(trimmed[k-1][1])
        return answer
