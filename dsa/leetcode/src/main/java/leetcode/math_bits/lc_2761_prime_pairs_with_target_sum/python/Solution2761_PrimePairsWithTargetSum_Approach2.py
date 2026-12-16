# Problem: Prime Pairs With Target Sum
# Approach: Number Theory || Sieve OF Eratosthenes
# Source: https://leetcode.com/problems/prime-pairs-with-target-sum/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2761_PrimePairsWithTargetSum_Approach2:
    def findPrimePairs(self, n):
        # sieve
        prime = [True] * (n+1)
        prime[0] = prime[1] = False
        for i in range(2, int(n**0.5)+1):
            if prime[i]:
                for j in range(i*i, n+1, i):
                    prime[j] = False

        primes = [i for i in range(2, n+1) if prime[i]]

        ans = []
        left, right = 0, len(primes)-1
        while right >= left:
            s = primes[left] + primes[right]
            if s == n:
                ans.append([primes[left], primes[right]])
                left += 1
            elif s > n:
                right -= 1
            else:
                left += 1
        return ans
