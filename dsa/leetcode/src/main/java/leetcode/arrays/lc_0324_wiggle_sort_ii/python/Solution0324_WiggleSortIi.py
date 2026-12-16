# Problem: Wiggle Sort II
# Approach: 🔥BEATS 💯 % 🎯 |✨SUPER EASY FOR BEGINNERS 👏
# Source: https://leetcode.com/problems/wiggle-sort-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0324_WiggleSortIi:
    def wiggleSort(self, nums: List[int]) -> None:

        nums.sort()
        mid = (len(nums)-1) // 2
        # print(nums[::2], nums[1::2], nums[mid::-1], nums[:mid:-1])
        nums[::2], nums[1::2] = nums[mid::-1], nums[:mid:-1]
