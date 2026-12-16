# Problem: Steps to Make Array Non-decreasing
# Approach: Easy to follow Solution!!!
# Source: https://leetcode.com/problems/steps-to-make-array-non-decreasing/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2289_StepsToMakeArrayNonDecreasing:
    def totalSteps(self, nums: List[int]) -> int:
        n = len(nums)
        dp = [0]*n
        st = []
        for i in range(n):
            steps = 0
            while st and nums[st[-1]] <= nums[i]:
                steps = max(steps, dp[st.pop()])
            if st:
                dp[i] = steps + 1
            else:
                dp[i] = 0
            st.append(i)
        return max(dp)
