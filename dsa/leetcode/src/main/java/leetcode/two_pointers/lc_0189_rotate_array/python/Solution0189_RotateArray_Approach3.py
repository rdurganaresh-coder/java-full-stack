# Problem: Rotate Array
# Approach: ⚡2 CODE SOLUTIONS⚡ (with & without Reversal)📗| BEATS 100%✅ [C++/Java/Python/Javascript]🪟
# Source: https://leetcode.com/problems/rotate-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0189_RotateArray_Approach3:
    def rotate(self, nums: List[int], k: int) -> None:
        n = len(nums)
        k = k % n
        if k == 0: return

        temp = nums[-k:]
        nums[k:] = nums[:-k]
        nums[:k] = temp
