# Problem: GCD Sort of an Array
# Approach: ◈ Python ◈ Union-Find ◈ Linear Sieve ◈ Prime Factors ◈ Smallest-Prime-Factor ◈ Connected Components
# Source: https://leetcode.com/problems/gcd-sort-of-an-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


# from atcoder.dsu import DSU
from functools import lru_cache
MAX_NUM = int(1e6)

class Solution1998_GcdSortOfAnArray_Approach3:
    def gcdSort(self, nums: List[int]) -> bool:
        N=len(nums)
        nums_sorted = list(sorted(nums))
        dsu = DSU(MAX_NUM+1)
        for ix,num in enumerate(nums):
            for pfactor in f_prime_factors(num):
                dsu.merge(pfactor,num)
        ok=True
        for num , num2swap in zip(nums,nums_sorted):
            if(not dsu.same(num,num2swap)):
                ok=False
                break
        return ok

@lru_cache(maxsize=None)
def f_lowest_prime_factor(N=MAX_NUM):
    """
    Reference: cp-algorithms.com/algebra/prime-sieve-linear.html
    """
    # lp[i] stores the Lowest Prime Factor of i.
    # pr stores the list of discovered prime numbers.
    lp = [0] * (N + 1)
    pr = []

    for i in range(2, N + 1):
        # If lp[i] is still 0, it means no smaller prime divided it. It is prime.
        if lp[i] == 0:
            lp[i] = i
            pr.append(i)

        # The Critical Inner Loop:
        # We multiply the current number 'i' by all known primes 'p'.
        for p in pr:
            # Prevent out-of-bounds array access
            if i * p > N:
                break

            # The lowest prime factor of (i * p) is strictly 'p'
            lp[i * p] = p

            # THE STRUCTURAL INVARIANT:
            # If 'p' is equal to the lowest prime factor of 'i', we must stop.
            # If we continue to a larger prime 'q', then the number (i * q) 
            # would have 'p' as its lowest prime factor, not 'q'.
            # Breaking here guarantees every composite is visited exactly once.
            if p == lp[i]:
                break
    return lp,pr

@lru_cache(maxsize=None)
def f_prime_factors(num,N=MAX_NUM):
    """Use precomputed lowest prime factor upto N to return the prime factors of number - num"""
    lp, _pr = f_lowest_prime_factor(N)
    factors = []
    while num > 1:
        p = lp[num]
        factors.append(p)
        # Strip all occurrences of this prime to avoid duplicates
        while num % p == 0:
            num //= p
    return factors
