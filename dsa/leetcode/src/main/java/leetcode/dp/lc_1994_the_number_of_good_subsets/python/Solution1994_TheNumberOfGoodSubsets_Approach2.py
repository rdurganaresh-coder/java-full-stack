# Problem: The Number of Good Subsets
# Approach: Solution in Python Beats 100%
# Source: https://leetcode.com/problems/the-number-of-good-subsets/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import Counter

class Solution1994_TheNumberOfGoodSubsets_Approach2:
    def numberOfGoodSubsets(self, nums:List[int]) -> int:
        mod = 10**9+7
        primes = [2, 3, 5, 7, 11, 13, 17, 19, 23, 29]
        n = len(primes)
        dp = {0:1}

        count = Counter(nums)

        for num in count:
            if num == 1: 
                continue 

            if num%4==0 or num%9==0 or num%25==0:
                # More than single power of prime
                continue

            num_mask = 0 
            for idx, p in enumerate(primes):
                if num%p == 0:
                    num_mask += (1<<idx)


            for mask in list(dp.keys()):
                if mask & num_mask:
                    # repeated prime number 
                    continue               
                new_mask = num_mask | mask
                dp[new_mask] = (dp.get(new_mask,0) + dp[mask]*count[num])%mod
        return (pow(2, count[1], mod))*(sum(dp.values())-1) % mod
