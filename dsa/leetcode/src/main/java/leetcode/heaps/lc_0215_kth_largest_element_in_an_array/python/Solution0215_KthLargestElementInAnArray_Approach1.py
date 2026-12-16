# Problem: Kth Largest Element in an Array
# Approach: 【Video】4 solutions with sorting, heap, counting sort and quick select
# Source: https://leetcode.com/problems/kth-largest-element-in-an-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0215_KthLargestElementInAnArray_Approach1:
    def findKthLargest(self, nums: List[int], k: int) -> int:
        nums.sort()
        return nums[len(nums) - k]
