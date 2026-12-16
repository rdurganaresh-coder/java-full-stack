# Problem: Sum of Good Numbers
# Approach: 👨🏻‍💻Super EASY CODE ✅✅ | C , C++ , JAVA , Python
# Source: https://leetcode.com/problems/sum-of-good-numbers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3452_SumOfGoodNumbers_Approach3:
    def sumOfGoodNumbers(self, nums: List[int], k: int) -> int:
        total_sum = 0
        for i in range(len(nums)):
            if (i - k < 0 or nums[i] > nums[i - k]) and (i + k >= len(nums) or nums[i] > nums[i + k]):
                total_sum += nums[i]
        return total_sum
