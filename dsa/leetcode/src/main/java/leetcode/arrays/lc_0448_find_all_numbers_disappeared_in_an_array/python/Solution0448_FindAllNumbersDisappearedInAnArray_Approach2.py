# Problem: Find All Numbers Disappeared in an Array
# Approach: Find All Numbers Disappeared in an Array - c0dewithd
# Source: https://leetcode.com/problems/find-all-numbers-disappeared-in-an-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0448_FindAllNumbersDisappearedInAnArray_Approach2:
  def findDisappearedNumbers(self, nums: list[int]) -> list[int]:
    for num in nums:
      index = abs(num) - 1
      nums[index] = -abs(nums[index])

    return [i + 1 for i, num in enumerate(nums) if num > 0]
