# Problem: House Robber IV
# Approach: ✔️ Binary Search | Python | C++ | Java | JS | C# | Go | Swift | Rust | Kotlin
# Source: https://leetcode.com/problems/house-robber-iv/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2560_HouseRobberIv_Approach2:
    def minCapability(self, nums: List[int], k: int) -> int:
        def can_steal_k_houses(capability):
            count = 0
            i = 0
            while i < len(nums):
                if nums[i] <= capability:
                    count += 1
                    i += 2 
                else:
                    i += 1
            return count >= k

        left, right = min(nums), max(nums)

        while left < right:
            mid = left + (right - left) // 2
            if can_steal_k_houses(mid):
                right = mid
            else:
                left = mid + 1

        return left
