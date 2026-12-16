# Problem: Manhattan Distances of All Arrangements of Pieces
# Approach: Brute Force to best solution with pen paper proof.
# Source: https://leetcode.com/problems/manhattan-distances-of-all-arrangements-of-pieces/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


MOD = 10**9 + 7
max_n = 10**5

# Precompute factorial and inverse factorial arrays
fact = [1] * (max_n + 1)
for i in range(1, max_n + 1):
    fact[i] = fact[i-1] * i % MOD

inv_fact = [1] * (max_n + 1)
inv_fact[max_n] = pow(fact[max_n], MOD - 2, MOD)
for i in range(max_n - 1, -1, -1):
    inv_fact[i] = inv_fact[i + 1] * (i + 1) % MOD

def comb(n, k):
    if n < 0 or k < 0 or k > n:
        return 0
    return ((fact[n] * inv_fact[k] % MOD) * inv_fact[n - k]) % MOD

class Solution3426_ManhattanDistancesOfAllArrangementsOfPieces_Approach1:
    def distanceSum(self, m: int, n: int, k: int) -> int:

        def calc(a,b):
            res = a*a*b*(b*b-1)//6
            res %= MOD
            return res

        res = comb(m*n-2,k-2)%MOD * (calc(m,n)+calc(n,m)) % MOD
        return res
