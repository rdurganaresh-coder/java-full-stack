# Problem: Triples with Bitwise AND Equal To Zero
# Approach: simple precomputation 
# Source: https://leetcode.com/problems/triples-with-bitwise-and-equal-to-zero/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0982_TriplesWithBitwiseAndEqualToZero_Approach1:
    def countTriplets(self, nums: List[int]) -> int:
        #find the triplets with bitwise and == 0 
        #should solve in O(n**2)

        #as stephen said we should keep the thinking towards the intuiton rather than the algo 

        #why we should we do it in O(N**2)

        #precompute the O(N**2) pairs ?? 


        #only 2**16 numbers so 2**16 and pairs are there 

        pairs=defaultdict(int)
        n=len(nums)
        for i in range(n):
            for j in range(n):
                pairs[(nums[i]&nums[j])]+=1
        cnt=0
        for i in range(n):
            for val in pairs:
                if (nums[i]&val)==0:
                    cnt+=pairs[val]
        return cnt
