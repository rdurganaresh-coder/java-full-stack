# Problem: Maximum Difference Between Increasing Elements
# Approach: 🔥BEATS 💯 % 🎯 |✨ 2 Approach 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART
# Source: https://leetcode.com/problems/maximum-difference-between-increasing-elements/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2016_MaximumDifferenceBetweenIncreasingElements_Approach2:
    def maximumDifference(self, nums: List[int]) -> int:
        ans = -1
        for i in range(len(nums) - 1):
            for j in range(i + 1, len(nums)):
                if nums[i] < nums[j]:
                    ans = max(ans, nums[j] - nums[i])
        return ans
