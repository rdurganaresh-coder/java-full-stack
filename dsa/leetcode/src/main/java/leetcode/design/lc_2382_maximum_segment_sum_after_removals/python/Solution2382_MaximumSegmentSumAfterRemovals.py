# Problem: Maximum Segment Sum After Removals
# Approach: Simple Python Solution - Beats 100%
# Source: https://leetcode.com/problems/maximum-segment-sum-after-removals/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class DSU:
    def __init__(self, n: int):
        self.p = list(range(n))
        self.sz = [0]*n
        self.sm = [0]*n
    def find(self, x: int) -> int:
        while self.p[x] != x:
            self.p[x] = self.p[self.p[x]]
            x = self.p[x]
        return x
    def union(self, a: int, b: int) -> int:
        ra, rb = self.find(a), self.find(b)
        if ra == rb:
            return self.sm[ra]
        if self.sz[ra] < self.sz[rb]:
            ra, rb = rb, ra
        self.p[rb] = ra
        self.sz[ra] += self.sz[rb]
        self.sm[ra] += self.sm[rb]
        return self.sm[ra]

class Solution2382_MaximumSegmentSumAfterRemovals:
    def maximumSegmentSum(self, nums: list[int], removeQueries: list[int]) -> list[int]:
        n = len(nums)
        dsu = DSU(n)
        on = [False]*n
        answer = [0]*n
        curr = 0
        for i in range(n-1, -1, -1):
            answer[i] = curr
            idx = removeQueries[i]
            on[idx] = True
            dsu.p[idx] = idx
            dsu.sz[idx] = 1
            dsu.sm[idx] = nums[idx]
            if idx > 0 and on[idx-1]:
                curr = max(curr, dsu.union(idx, idx-1))
            if idx+1 < n and on[idx+1]:
                curr = max(curr, dsu.union(idx, idx+1))
            curr = max(curr, dsu.sm[dsu.find(idx)])
        return answer
