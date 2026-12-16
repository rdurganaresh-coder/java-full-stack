# Problem: Largest Component Size by Common Factor
# Approach: Python3 | Sieve (SPF) + DSU | O(V log log V + n log V) | 630ms beats 89%
# Source: https://leetcode.com/problems/largest-component-size-by-common-factor/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0952_LargestComponentSizeByCommonFactor:
    def largestComponentSize(self, nums: List[int]) -> int:
        n = len(nums)

        M = max(nums) + 1
        spf = list(range(M))
        for i in range(2, isqrt(M) + 1):
            if spf[i] == i:
                for j in range(i * i, M, i):
                    if spf[j] == j:
                        spf[j] = i

        parent = {}

        def find(x):
            if x not in parent:
                parent[x] = x
            while parent[x] != x:
                parent[x] = parent[parent[x]]
                x = parent[x]
            return x

        def union(a, b):
            ra, rb = find(a), find(b)
            if ra != rb:
                parent[rb] = ra

        for i, v in enumerate(nums):
            while v > 1:
                union(i, -spf[v])
                v //= spf[v]

        return max(Counter(find(i) for i in range(n)).values())
