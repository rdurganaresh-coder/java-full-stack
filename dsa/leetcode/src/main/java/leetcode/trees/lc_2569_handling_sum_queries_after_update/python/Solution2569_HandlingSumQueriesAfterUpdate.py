# Problem: Handling Sum Queries After Update
# Approach: Segment Tree - lazy propagation
# Source: https://leetcode.com/problems/handling-sum-queries-after-update/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Seg:
    def __init__(self, n):
        self.n = n
        self.T = [None]*(4*n)
        self.lazy = [False]*(4*n)

    def build(self, P, node=1, l=0, r=None):
        if r is None: r = self.n - 1

        if l == r:
            self.T[node] = P[r + 1] - P[l]
        else:
            mid = (l + r)//2
            self.T[node] = self.build(P, node*2, l, mid) + self.build(P, node*2+1, mid+1, r)
        return self.T[node]

    def update(self, ql, qr, node=1, l=0, r=None):
        if r is None: r = self.n - 1

        if self.lazy[node]:
            self.push(node, l, r)

        if qr < l or r < ql:
            return self.T[node]

        if ql <= l <= r <= qr:
            self.push(node, l, r)
            return self.T[node]

        mid = (l + r)//2
        self.T[node] = self.update(ql, qr, node*2, l, mid) + self.update(ql, qr, node*2+1, mid+1, r)
        return self.T[node]

    def push(self, node, l, r):
        self.T[node] = r - l + 1 - self.T[node]
        self.lazy[node] = False
        if l != r:
            self.lazy[node*2]   = not self.lazy[node*2]
            self.lazy[node*2+1] = not self.lazy[node*2+1]

    def count(self):
        return self.T[1]

class Solution2569_HandlingSumQueriesAfterUpdate:
    def handleQuery(self, nums1: List[int], nums2: List[int], queries: List[List[int]]) -> List[int]:
        P = list(itertools.accumulate(nums1, initial=0))
        seg = Seg(len(nums1))
        seg.build(P)

        total = sum(nums2)
        res = []
        for q in queries:
            if q[0] == 1:
                _, l, r = q
                seg.update(l, r)
            elif q[0] == 2:
                _, p, __ = q
                total += seg.count()*p
            else:
                res.append(total)
        return res
