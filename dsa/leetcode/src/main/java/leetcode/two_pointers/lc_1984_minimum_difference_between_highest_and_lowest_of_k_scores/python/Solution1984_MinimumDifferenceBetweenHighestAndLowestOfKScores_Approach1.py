# Problem: Minimum Difference Between Highest and Lowest of K Scores
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/minimum-difference-between-highest-and-lowest-of-k-scores/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1984_MinimumDifferenceBetweenHighestAndLowestOfKScores_Approach1:
    def minimumDifference(self, nums: List[int], k: int) -> int:
        nums.sort()
        return min(nums[i + k - 1] - nums[i] for i in range(len(nums) - k + 1))
