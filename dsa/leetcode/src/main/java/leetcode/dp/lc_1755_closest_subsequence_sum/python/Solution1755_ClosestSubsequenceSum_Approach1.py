# Problem: Closest Subsequence Sum
# Approach: 53ms and half the memory usage: Schroeppel-Shamir's algorithm
# Source: https://leetcode.com/problems/closest-subsequence-sum/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1755_ClosestSubsequenceSum_Approach1:
    def minAbsDifference(self, nums: list[int], goal: int) -> int:
        def sums(arr):
            s = {0}
            for x in arr:
                s |= {v + x for v in s}
            return sorted(s)

        def advance(heap, arr1, arr2):
            top = heap[0][0]
            while heap and heap[0][0] == top:
                _, i, j = heap[0]
                j += 1
                if j < len(arr2):
                    heapreplace(heap, (arr1[i] + arr2[j], i, j))
                else:
                    heappop(heap)

        A = sums(nums[::4])
        B = sums(nums[1::4])
        C = sums([-v for v in nums[2::4]])
        D = sums([-v for v in nums[3::4]])
        X = [(a + B[0], i, 0) for i, a in enumerate(A)]
        Y = [(c + D[0], i, 0) for i, c in enumerate(C)]
        best = abs(goal)

        while best and X and Y:
            diff = X[0][0] - Y[0][0] - goal
            if diff < 0:
                best = min(best, -diff)
                advance(X, A, B)
            else:
                best = min(best, diff)
                advance(Y, C, D)
        return best
