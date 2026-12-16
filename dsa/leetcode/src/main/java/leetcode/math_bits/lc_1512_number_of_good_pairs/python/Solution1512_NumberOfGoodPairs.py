# Problem: Number of Good Pairs
# Approach: 【Video】How we think about a solution - Python, JavaScript, Java, C++
# Source: https://leetcode.com/problems/number-of-good-pairs/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1512_NumberOfGoodPairs:
    def numIdenticalPairs(self, nums: List[int]) -> int:
        count = 0
        for i in range(len(nums)):
            for j in range(i + 1, len(nums)):
                if nums[i] == nums[j]:
                    count += 1

        return count
