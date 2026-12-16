# Problem: Minimum Absolute Difference Queries
# Approach: Easy Python Solution
# Source: https://leetcode.com/problems/minimum-absolute-difference-queries/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from bisect import bisect_left, bisect_right

class Solution1906_MinimumAbsoluteDifferenceQueries_Approach3:
    def minDifference(self, nums: List[int], queries: List[List[int]]) -> List[int]:
        occurence = {i: [] for i in range(1, 101)}

        for i, v in enumerate(nums):
            occurence[v].append(i)

        answer = []

        for s, e in queries:
            possible = []

            for i in range(1, 101):
                occ = occurence[i]
                left = bisect_left(occ, s, 0, len(occ))
                right = bisect_right(occ, e, 0, len(occ))
                if right - left >= 1:
                    possible.append(i)

            mini = float('inf')
            for i in range(1, len(possible)):
                mini = min(possible[i] - possible[i-1], mini)

            answer.append(mini if mini != float('inf') else -1)

        return answer
