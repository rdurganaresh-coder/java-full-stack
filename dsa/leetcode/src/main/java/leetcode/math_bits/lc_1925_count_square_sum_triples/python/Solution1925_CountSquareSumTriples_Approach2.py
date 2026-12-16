# Problem: Count Square Sum Triples
# Approach: Euclid's formula+ Euclidean Algo in O(n)|beats 100%
# Source: https://leetcode.com/problems/count-square-sum-triples/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1925_CountSquareSumTriples_Approach2:
    def countTriples(self, n: int) -> int:
        cnt=0
        nsqrt=int(sqrt(n))
        for s in range(2, nsqrt+1):
            for t in range((s&1)+1, s, 2):
                if gcd(s,t)!=1: continue
                c=s*s+t*t
                if c>n: break
                k=n//c
                cnt+=2*k
        return cnt
