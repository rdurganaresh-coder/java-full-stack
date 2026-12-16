# Problem: Maximum Prime Difference
# Approach: Sieve Of Eratosthenes || Number Theory
# Source: https://leetcode.com/problems/maximum-prime-difference/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3115_MaximumPrimeDifference:
    def maximumPrimeDifference(self, nums):
        # sieve up to 100
        prime = [True] * 101
        prime[0] = prime[1] = False
        for i in range(2, 11):
            if prime[i]:
                for j in range(i*i, 101, i):
                    prime[j] = False

        ptr1, ptr2 = 0, len(nums)-1
        while ptr1 < len(nums) and not prime[nums[ptr1]]:
            ptr1 += 1
        while ptr2 >= 0 and not prime[nums[ptr2]]:
            ptr2 -= 1
        return ptr2 - ptr1
