# Problem: Maximum and Minimum Sums of at Most Size K Subarrays
# Approach: [Python] Stack
# Source: https://leetcode.com/problems/maximum-and-minimum-sums-of-at-most-size-k-subarrays/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3430_MaximumAndMinimumSumsOfAtMostSizeKSubarrays_Approach3:
    def minMaxSubarraySum(self, A: List[int], k: int) -> int:
        def f(a):
            # Find the sum of max(a - ki, 0) with 1 <= ki <= k
            if a <= k:
                return a * (a - 1) // 2
            return ((a - 1) + (a - k)) * k // 2

        def check(A):
            # Find left and right boundary for A[i] as max
            n = len(A)
            left = [-1] * n
            right = [n] * n
            s = []
            for i in range(n):
                while s and A[s[-1]] < A[i]:
                    right[s.pop()] = i
                left[i] = s[-1] if s else -1
                s.append(i)
            # Find the number of subarray of length <= k
            res = 0
            for i in range(n):
                l, r = left[i], right[i]
                res += (f(r - l) - f(i - l) - f(r - i)) * A[i]
            return res
        return check(A) - check([-a for a in A])
