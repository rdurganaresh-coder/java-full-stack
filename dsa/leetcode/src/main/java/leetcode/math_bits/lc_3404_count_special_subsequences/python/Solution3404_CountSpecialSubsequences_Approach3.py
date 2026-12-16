# Problem: Count Special Subsequences
# Approach: [Python3] frequency table 
# Source: https://leetcode.com/problems/count-special-subsequences/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3404_CountSpecialSubsequences_Approach3:
    def numberOfSubsequences(self, nums: List[int]) -> int:
        n = len(nums)
        freq = Counter()
        ans = 0 
        for i in range(n): 
            for j in range(i-3): 
                freq[nums[i-2]/nums[j]] += 1
            for j in range(i+2, n): 
                ans += freq[nums[i]/nums[j]]
        return ans
