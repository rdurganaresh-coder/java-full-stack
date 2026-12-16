# Problem: Prime Pairs With Target Sum
# Approach: Prime pairs with target sum sol. in py
# Source: https://leetcode.com/problems/prime-pairs-with-target-sum/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2761_PrimePairsWithTargetSum_Approach1:
    def findPrimePairs(self, n: int) -> List[List[int]]:
        prime = [True] * (n + 1)
        prime[0] = prime[1] = False

        for i in range(2, int(n**0.5) + 1):
            if prime[i]:
                for j in range(i * i, n + 1, i):
                    prime[j] = False

        res = []

        for i in range(2, n // 2 + 1):
            rem = n - i

            if prime[i] and prime[rem]:
                res.append([i, rem])

        return res
