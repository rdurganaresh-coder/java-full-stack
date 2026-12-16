# Problem: Number of Subarrays With GCD Equal to K
# Approach: simple solution using sets and map in py
# Source: https://leetcode.com/problems/number-of-subarrays-with-gcd-equal-to-k/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2447_NumberOfSubarraysWithGcdEqualToK_Approach2:
    def subarrayGCD(self, nums: List[int], k: int) -> int:
        """
        count number of subarrays with gcd = k 

        one things is true gcd is montonic 

        while increasing it decreases 

        but how to remove the contribution of gcd from window 

        for 10**9 the most prime factors number can have is 
        2 3 5 7 9 11 13 17 19 23 31 

        keep the contribution of primes ??

        but to keep the prime factor map and find Gcd it is not fessible

        n is 10**5 how to solve  
        """
        prev=set()
        prev_mp=defaultdict(int)
        cnt=0
        for val in nums:
            curr=set()
            curr_mp=defaultdict(int)
            curr.add(val)
            curr_mp[val]+=1
            for prev_val in prev:
                gc=gcd(prev_val,val)
                curr.add(gc)
                curr_mp[gc]+=prev_mp[prev_val]
            prev=curr
            prev_mp=curr_mp
            cnt+=prev_mp[k]
        return cnt
