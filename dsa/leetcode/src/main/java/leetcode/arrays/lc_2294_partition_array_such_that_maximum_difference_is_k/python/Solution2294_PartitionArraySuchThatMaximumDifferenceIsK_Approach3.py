# Problem: Partition Array Such That Maximum Difference Is K
# Approach: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART
# Source: https://leetcode.com/problems/partition-array-such-that-maximum-difference-is-k/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2294_PartitionArraySuchThatMaximumDifferenceIsK_Approach3:
    def partitionArray(self, nums: list[int], k: int) -> int:
        nums.sort()
        ans = 1
        l = 0
        for i in range(1, len(nums)):
            if nums[i] - nums[l] > k:
                ans += 1
                l = i
        return ans
