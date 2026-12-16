# Problem: Split the Array to Make Coprime Products
# Approach: Beats 100% | O(M log log M + n * (log M / log log M))
# Source: https://leetcode.com/problems/split-the-array-to-make-coprime-products/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


# Precompute distinct prime factors for every number up to 10^6
MAXN = 10**6 + 1

sieve = [[] for _ in range(MAXN)]

for i in range(2, MAXN):
    if not sieve[i]:                     # i is prime
        for j in range(i, MAXN, i):
            sieve[j].append(i)


class Solution2584_SplitTheArrayToMakeCoprimeProducts:
    def findValidSplit(self, nums: List[int]) -> int:
        """
        Idea:
        A split is invalid if some prime factor appears on both sides.

        We greedily maintain the farthest index 'ans' that must belong
        to the left side because of shared prime factors.

        For every prime:
        - first time seen -> store its first index
        - seen again while its first occurrence is inside current left segment
          -> we must extend the segment to current index

        Similar to interval merging / partition labels.
        """

        firstIndex = {}
        ans = 0

        for i, num in enumerate(nums):

            for prime in sieve[num]:

                # First occurrence of this prime
                if prime not in firstIndex:
                    firstIndex[prime] = i

                # Prime already exists in current left segment,
                # so current index must also stay in left segment
                elif firstIndex[prime] <= ans:
                    ans = i

        return -1 if ans == len(nums) - 1 else ans
