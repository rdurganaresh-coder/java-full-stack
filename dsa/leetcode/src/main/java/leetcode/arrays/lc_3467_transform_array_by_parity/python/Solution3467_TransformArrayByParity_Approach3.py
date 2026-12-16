# Problem: Transform Array by Parity
# Approach: Clean & Simple ✨ | Easy Explanation 🧠 | Beats 100% 💯 | Efficient ⚡
# Source: https://leetcode.com/problems/transform-array-by-parity/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3467_TransformArrayByParity_Approach3:
    def transformArray(self, nums):
        for i in range(len(nums)):
            if nums[i] % 2 == 0:
                nums[i] = 0
            else:
                nums[i] = 1
        nums.sort()
        return nums
