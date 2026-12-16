# Problem: GCD Sort of an Array
# Approach: Python3 | Same Graph as LC952 | SPF Sieve + Union-Find | O(V log log V + n log n)
# Source: https://leetcode.com/problems/gcd-sort-of-an-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1998_GcdSortOfAnArray_Approach1:
    def gcdSort(self, nums: List[int]) -> bool:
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

        for v in nums:
            x = v
            while x > 1:
                union(v, -spf[x])
                x //= spf[x]

        return all(find(a) == find(b) for a, b in zip(nums, sorted(nums)))
