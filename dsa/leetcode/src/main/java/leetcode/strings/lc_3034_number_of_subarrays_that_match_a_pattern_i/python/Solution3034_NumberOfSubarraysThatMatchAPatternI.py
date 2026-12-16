# Problem: Number of Subarrays That Match a Pattern I
# Approach: Rolling hash with ternary representation, T: O(n+m), M: O(1)
# Source: https://leetcode.com/problems/number-of-subarrays-that-match-a-pattern-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3034_NumberOfSubarraysThatMatchAPatternI:
    def countMatchingSubarrays(self, nums: List[int], pattern: List[int]) -> int:

        def ternary(idx):
            if nums[idx] < nums[idx+1]:
                return 2
            elif nums[idx] == nums[idx+1]:
                return 1
            else:
                return 0

        MOD1 = 1_000_000_007
        n, m = len(nums), len(pattern)

        # Compute pattern hash in correct order
        patt_num = 0
        for ele in pattern:
            patt_num = (patt_num * 3 + (ele + 1)) % MOD1

        ans = 0
        curr_num = 0
        multiplier = pow(3, m - 1, MOD1)  # Precompute 3^(m-1) % MOD1


        for i in range(n - 1):
            if i < m - 1:
                # Building the initial hash
                curr_num = (curr_num * 3 + ternary(i)) % MOD1
            elif i == m-1:
                curr_num = (curr_num * 3 + ternary(i)) % MOD1
                if curr_num == patt_num:
                    ans += 1
            else:
                curr_num = ((curr_num - ternary(i-m) * multiplier) * 3 + ternary(i)) % MOD1
                if curr_num == patt_num:
                    ans += 1
        return ans
