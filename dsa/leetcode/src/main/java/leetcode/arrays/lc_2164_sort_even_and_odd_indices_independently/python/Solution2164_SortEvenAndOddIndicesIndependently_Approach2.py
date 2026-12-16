# Problem: Sort Even and Odd Indices Independently
# Approach: !!! EFFECTIVE 100% SPEED APPROACH !!!
# Source: https://leetcode.com/problems/sort-even-and-odd-indices-independently/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2164_SortEvenAndOddIndicesIndependently_Approach2:
    def sortEvenOdd(self, nums: List[int]) -> List[int]:

        even = sorted(nums[::2], reverse = True)
        odd = sorted(nums[1::2])

        for i in range(len(nums)):
            if i % 2 == 0:
                nums[i] = even.pop()
            else:
                nums[i] = odd.pop()

        return nums
