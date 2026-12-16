# Problem: Number of Pairs of Strings With Concatenation Equal to Target
# Approach: EASY BRUTE FORCE SOLUTION
# Source: https://leetcode.com/problems/number-of-pairs-of-strings-with-concatenation-equal-to-target/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2023_NumberOfPairsOfStringsWithConcatenationEqualToTarget:
    def numOfPairs(self, nums: List[str], target: str) -> int:
        count=0
        for i in range(len(nums)):
            for j in range(0,len(nums)):
                if(i!=j and nums[i]+nums[j]==target):
                    print(nums[i],nums[j],sep=" ",end="\n")
                    count+=1
        return count
