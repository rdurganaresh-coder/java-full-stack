# Problem: Sum of Largest Prime Substrings
# Approach: [Python3/C++/Java/Go] BruteForce - Simple Solution
# Source: https://leetcode.com/problems/sum-of-largest-prime-substrings/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3556_SumOfLargestPrimeSubstrings_Approach2:
    def sumOfLargestPrimes(self, s: str) -> int:
        def is_prime(num):
            if num <= 1:
                return False
            if num <= 3:
                return True
            if num % 2 == 0 or num % 3 == 0:
                return False
            i = 5
            while i * i <= num:
                if num % i == 0 or num % (i + 2) == 0:
                  return False
                i += 6
            return True

        primes = set()
        n = len(s)
        for i in range(n):
            c = int(s[i])
            if is_prime(c): primes.add(c)
            for j in range(i + 1, n):
                c = c * 10 + int(s[j])
                if is_prime(c): primes.add(c)

        return sum(sorted(primes, reverse=True)[:3])
