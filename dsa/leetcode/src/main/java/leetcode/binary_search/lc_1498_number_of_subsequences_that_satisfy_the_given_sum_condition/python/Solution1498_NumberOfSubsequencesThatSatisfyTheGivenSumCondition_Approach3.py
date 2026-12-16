# Problem: Number of Subsequences That Satisfy the Given Sum Condition
# Approach: 🔥🔥🔥 Easy Python Solution with Video 🔥🔥🔥
# Source: https://leetcode.com/problems/number-of-subsequences-that-satisfy-the-given-sum-condition/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


MOD: int = 10**9 + 7
class Solution1498_NumberOfSubsequencesThatSatisfyTheGivenSumCondition_Approach3:
    def numSubseq(self, nums: List[int], target: int) -> int:
        ans: int = 0

        nums.sort()
        for start_idx in range(len(nums)):
            # We are counting the number of valid subsequences THAT HAVE nums[start_idx] and THAT DO NOT HAVE 
            # any elements from nums[0:start_idx]

            # Binary Search to find end_idx the "furthest-to-the-right" element such that min + max <= target
            left: int = start_idx - 1
            right: int = len(nums) - 1
            while left < right:
                mid: int = (left + right + 1) // 2
                if nums[start_idx] + nums[mid] <= target:
                    left = mid
                else:
                    right = mid - 1

            # at this point left = right and I can take any elements from start_idx + 1 to left to form a valid
            # subsequence (start_idx is to be taken anyway)
            if left == start_idx - 1:
                # that means nothing is valid
                break

            # arr = [5, 6, 11] target 11
            #        ^
            #           ^
            # left - start_idx
            ans += pow(2, left - start_idx, MOD)
            ans %= MOD

        return ans
