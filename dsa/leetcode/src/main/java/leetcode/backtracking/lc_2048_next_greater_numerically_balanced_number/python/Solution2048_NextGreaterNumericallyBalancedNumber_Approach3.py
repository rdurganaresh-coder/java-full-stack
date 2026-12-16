# Problem: Next Greater Numerically Balanced Number
# Approach: Next Greater Numerically Balanced Number | Most Efficient | Java | C++ | Python3 | C | C# | Go | JS
# Source: https://leetcode.com/problems/next-greater-numerically-balanced-number/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


def generate(num: int, count: list[int], nums: list[int]) -> None:
    if num > 0 and is_beautiful(count):
        nums.append(num)
    if num > 1224444:
        return

    for d in range(1, 8):
        if count[d] < d:
            count[d] += 1
            generate(num * 10 + d, count, nums)
            count[d] -= 1

def is_beautiful(count: list[int]) -> bool:
    for d in range(1, 8):
        if count[d] != 0 and count[d] != d:
            return False
    return True

nums = []
generate(0, [0]*10, nums)
nums.sort()

class Solution2048_NextGreaterNumericallyBalancedNumber_Approach3:    
    def nextBeautifulNumber(self, n: int) -> int:
        res = bisect_right(nums, n)
        return nums[res]
