# Problem: Sort Array By Parity
# Approach: 【Video】How we think about a solution - One Pointer - Python, JavaScript, Java, C++
# Source: https://leetcode.com/problems/sort-array-by-parity/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0905_SortArrayByParity:
    def sortArrayByParity(self, nums: List[int]) -> List[int]:
        left = 0

        for i in range(len(nums)):
            if nums[i] % 2 == 0:
                nums[left], nums[i] = nums[i], nums[left]
                left += 1

        return nums
