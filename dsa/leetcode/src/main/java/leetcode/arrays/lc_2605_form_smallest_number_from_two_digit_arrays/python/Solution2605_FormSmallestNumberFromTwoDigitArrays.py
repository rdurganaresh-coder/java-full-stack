# Problem: Form Smallest Number From Two Digit Arrays
# Approach: 2605. Form Smallest Number From Two Digit, Time complexity: O(N), Space complexity: O(N)
# Source: https://leetcode.com/problems/form-smallest-number-from-two-digit-arrays/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2605_FormSmallestNumberFromTwoDigitArrays:
    def minNumber(self, nums_1, nums_2):
        nums_set_1 = set(nums_1)
        nums_set_2 = set(nums_2)
        nums_set_intersection = nums_set_1.intersection(nums_set_2)
        min_nums_1 = min(nums_1)
        min_nums_2 = min(nums_2)

        if (len(nums_set_intersection) > 0):
            return min(list(nums_set_intersection))
        elif (min_nums_1 < min_nums_2):
            return int(str(min_nums_1)+str(min_nums_2))
        else:
            return int(str(min_nums_2)+str(min_nums_1))
