# Problem: Minimum Adjacent Swaps for K Consecutive Ones
# Approach: Minimum Adjacent Swaps for K Consecutive Ones
# Source: https://leetcode.com/problems/minimum-adjacent-swaps-for-k-consecutive-ones/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


import numpy as np

class Solution1703_MinimumAdjacentSwapsForKConsecutiveOnes_Approach3:
    def minMoves(self, nums: List[int], k: int) -> int:
        arr = np.asarray(nums)

        indices = np.flatnonzero(arr)      
        m = indices.size

        # Adjust positions to remove spacing between 1s
        adj = indices - np.arange(m)

        # Prefix sum for fast range-sum queries
        pref = np.concatenate(([0], np.cumsum(adj)))

        k = int(k)

        # Create sliding windows in vectorized form
        lefts = np.arange(0, m - k + 1)
        rights = lefts + k - 1
        mids = (lefts + rights) >> 1

        medians = adj[mids]

        # Cost for left half
        left_cost = (
            medians * (mids - lefts)
            - (pref[mids] - pref[lefts])
        )

        # Cost for right half
        right_cost = (
            (pref[rights + 1] - pref[mids + 1])
            - medians * (rights - mids)
        )

        total_cost = left_cost + right_cost

        return int(total_cost.min())
