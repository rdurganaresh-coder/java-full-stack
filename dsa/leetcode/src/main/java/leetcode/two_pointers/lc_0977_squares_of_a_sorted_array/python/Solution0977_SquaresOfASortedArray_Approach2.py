# Problem: Squares of a Sorted Array
# Approach: NeetCode Python
# Source: https://leetcode.com/problems/squares-of-a-sorted-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


# Time: O(n), one pass using two pointers.
# Space: O(1), output array is not considered for space complexity.

class Solution0977_SquaresOfASortedArray_Approach2:
    def sortedSquares(self, nums: List[int]) -> List[int]:
        n = len(nums)
        res = [0] * n
        l, r = 0, n - 1
        
        while l <= r:
            left, right = abs(nums[l]), abs(nums[r])
            if left > right:
                res[r - l] = left * left
                l += 1
            else:
                res[r - l] = right * right
                r -= 1
        return res
