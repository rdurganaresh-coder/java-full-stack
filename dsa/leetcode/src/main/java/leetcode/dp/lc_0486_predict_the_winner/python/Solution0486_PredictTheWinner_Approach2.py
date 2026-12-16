# Problem: Predict the Winner
# Approach: Beats 100% | Simple 1D DP | C++ Java Python 
# Source: https://leetcode.com/problems/predict-the-winner/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0486_PredictTheWinner_Approach2:
    def predictTheWinner(self, nums: List[int]) -> bool:
        n = len(nums)
        if n % 2 == 0: 
            return True

        dp = list(nums)
        for i in range(n - 2, -1, -1):
            for j in range(i + 1, n):
                dp[j] = max(nums[i] - dp[j], nums[j] - dp[j - 1])
        return dp[-1] >= 0
