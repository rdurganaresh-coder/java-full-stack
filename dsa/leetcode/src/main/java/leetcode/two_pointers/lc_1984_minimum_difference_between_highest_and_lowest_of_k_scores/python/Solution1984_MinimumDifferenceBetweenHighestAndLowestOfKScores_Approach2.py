# Problem: Minimum Difference Between Highest and Lowest of K Scores
# Approach: (radix) sort then sliding window -> 1-liner|beats 100%
# Source: https://leetcode.com/problems/minimum-difference-between-highest-and-lowest-of-k-scores/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1984_MinimumDifferenceBetweenHighestAndLowestOfKScores_Approach2:
    def minimumDifference(self, nums: List[int], k: int) -> int:
        return  nums.sort() or min(R-L for L, R in zip(nums, nums[k-1:]))
