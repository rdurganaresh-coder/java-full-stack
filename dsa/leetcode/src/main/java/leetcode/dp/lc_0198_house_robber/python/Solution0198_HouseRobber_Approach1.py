# Problem: House Robber
# Approach: 🚀 STEP-WISE ANALYSIS ✅EXPLANATION💻| BEATS 100%🌀| EASY SOLUTION ⚡[C++/Java/python/Js]🍨💌
# Source: https://leetcode.com/problems/house-robber/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from typing import List

class Solution0198_HouseRobber_Approach1:
    def rob(self, nums: List[int]) -> int:
        if len(nums) == 1:
            return nums[0]

        prev1, prev2 = 0, 0
        for num in nums:
            prev1, prev2 = max(prev2 + num, prev1), prev1

        return prev1
