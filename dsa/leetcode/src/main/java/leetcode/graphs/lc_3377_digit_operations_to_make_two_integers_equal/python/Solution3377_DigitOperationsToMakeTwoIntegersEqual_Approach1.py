# Problem: Digit Operations to Make Two Integers Equal
# Approach: Sieve of Eratosthenes + dijkstra + math
# Source: https://leetcode.com/problems/digit-operations-to-make-two-integers-equal/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3377_DigitOperationsToMakeTwoIntegersEqual_Approach1:
    def minOperations(self, n: int, m: int) -> int:
        def build_prime(n):
            N = 10**int(math.log10(n)+1)
            tmp, primes = [True] * N, []
            for num in range(2, N-1):
                if tmp[num] == False: continue
                primes.append(num)
                t_num = num * num
                while t_num < N:
                    tmp[t_num] = False
                    t_num += num
            return primes

        def variations(num):
            variants = []
            s = str(num)
            for i in range(len(s)):
                c_n = int(s[i])
                if c_n < 9: variants.append(int(s[:i]+str(c_n+1)+s[i+1:]))
                if c_n > 0: variants.append(int(s[:i]+str(c_n-1)+s[i+1:]))
            return variants


        primes = set(build_prime(max(n, m)))

        # input validation if one of them is prime
        if n in primes or m in primes: return -1

        distance = [math.inf] * int(math.pow(10, int(math.log10(max(n,m))+1)))
        heap = [(n, n)]
        while heap:
            total, num = heapq.heappop(heap)
            # num is prime
            if num in primes: continue
            if total >= distance[num]: continue
            # solution is founded
            if num == m: return total
            distance[num] = total
            for n_num in variations(num): heapq.heappush(heap, (total+n_num, n_num))


        return -1
