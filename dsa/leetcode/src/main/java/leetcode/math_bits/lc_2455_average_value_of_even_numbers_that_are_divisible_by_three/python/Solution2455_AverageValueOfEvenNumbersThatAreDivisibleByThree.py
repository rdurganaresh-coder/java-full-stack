# Problem: Average Value of Even Numbers That Are Divisible by Three
# Approach: 2455. Average Value of Even Numbers That..., Time complexity: O(N), Space complexity: O(1)
# Source: https://leetcode.com/problems/average-value-of-even-numbers-that-are-divisible-by-three/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


import math

class Solution2455_AverageValueOfEvenNumbersThatAreDivisibleByThree:
    def averageValue(self, nums: List[int]) -> int:
        len_nums = len(nums)

        sum_even_nums_divisible_by_three = 0
        count_even_nums_divisible_by_three = 0
        i = 0
        while (i < len_nums):
            num = nums[i]
            if (num % 6 == 0):
                sum_even_nums_divisible_by_three += nums[i]
                count_even_nums_divisible_by_three += 1
            i += 1

        return math.floor(sum_even_nums_divisible_by_three / max(1, count_even_nums_divisible_by_three))
