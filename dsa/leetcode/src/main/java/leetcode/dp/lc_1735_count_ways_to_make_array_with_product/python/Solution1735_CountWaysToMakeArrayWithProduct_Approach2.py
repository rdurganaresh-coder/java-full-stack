# Problem: Count Ways to Make Array With Product
# Approach: Python || math || Simple Solution
# Source: https://leetcode.com/problems/count-ways-to-make-array-with-product/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1735_CountWaysToMakeArrayWithProduct_Approach2:
    def waysToFillArray(self, queries: List[List[int]]) -> List[int]:

        md = (10 ** 9) + 7
        def sieve(n):
            if n < 2:
                return []

            prime = [True] * (n + 1)
            prime[0] = prime[1] = False

            p = 2
            while p * p <= n:
                if prime[p]:
                    for i in range(p * p, n + 1, p):
                        prime[i] = False
                p += 1

            return [i for i, is_prime in enumerate(prime) if is_prime]

        mx = -math.inf
        for i in queries:
            mx = max(mx, i[1])

        primes = sieve(mx)

        @cache
        def hel1(n):
            ans = []
            for i in primes:
                if i > n:
                    break
                hold = 0
                while n % i == 0:
                    hold += 1
                    n //= i
                if hold != 0:
                    ans.append(hold)
            return ans

        l = len(queries)
        ans = [1] * l
        for i, j in enumerate(queries):
            [a, b] = j
            prod = 1
            for k in hel1(b):
                prod = (prod * math.comb(a + k - 1, k)) % md
            ans[i] = prod
        return ans
