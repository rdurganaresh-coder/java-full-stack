# Problem: Transform Array to All Equal Elements
# Approach:  [Beats 98.04%🔥] | Easiest Solution and Code using Greedy🚀| Java, Python, C++, JavaScript 
# Source: https://leetcode.com/problems/transform-array-to-all-equal-elements/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3576_TransformArrayToAllEqualElements_Approach1:
    def canMakeEqual(self, nums: List[int], k: int) -> bool:
        def check(nums, k, tar):
            arr = nums[:]
            count = 0
            for i in range(len(nums) - 1):
                if arr[i] != tar:
                    arr[i] *= -1
                    arr[i + 1] *= -1
                    count += 1
                    if count > k:
                        return False
            return arr[-1] == tar

        return check(nums, k, 1) or check(nums, k, -1)
