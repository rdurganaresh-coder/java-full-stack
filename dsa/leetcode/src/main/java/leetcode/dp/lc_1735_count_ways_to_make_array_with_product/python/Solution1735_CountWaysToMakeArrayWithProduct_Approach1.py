# Problem: Count Ways to Make Array With Product
# Approach: Stars and bars
# Source: https://leetcode.com/problems/count-ways-to-make-array-with-product/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1735_CountWaysToMakeArrayWithProduct_Approach1:
    def waysToFillArray(self, queries: List[List[int]]) -> List[int]:
        def primes(n):
            ret = []
            p = 2
            while p * p <= n:
                while n % p == 0:
                    ret.append(p)
                    n //= p
                p += 1
            if n != 1:
                ret.append(n)
            return ret

        ans = []
        for q in queries:
            a = 1
            prime_count = collections.Counter(primes(q[1]))
            for p, c in prime_count.items():
                a *= math.comb(q[0] + c - 1, q[0] - 1)
            ans.append(a % (10 ** 9 + 7))
        return ans
