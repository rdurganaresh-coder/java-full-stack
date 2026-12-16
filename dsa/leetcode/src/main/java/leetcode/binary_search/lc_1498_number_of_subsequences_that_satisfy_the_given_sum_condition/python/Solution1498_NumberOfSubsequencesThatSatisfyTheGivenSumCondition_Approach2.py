# Problem: Number of Subsequences That Satisfy the Given Sum Condition
# Approach: Sort+2-pointer vs Counting sort+binary search||C++11ms beats 99.40%
# Source: https://leetcode.com/problems/number-of-subsequences-that-satisfy-the-given-sum-condition/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1498_NumberOfSubsequencesThatSatisfyTheGivenSumCondition_Approach2:
    def numSubseq(self, nums: List[int], target: int) -> int:
        n, mod=len(nums), 10**9+7
        nums.sort()
        l, r=0, n-1
        ans=0
        while l<=r:
            if nums[l]+nums[r]<=target:
                ans+=(1<<(r-l))
                if ans>=mod: ans%=mod
                l+=1
            else:
                #r-=1
                r=bisect.bisect_right(nums, target-nums[l], lo=l, hi=r)-1
        return ans
