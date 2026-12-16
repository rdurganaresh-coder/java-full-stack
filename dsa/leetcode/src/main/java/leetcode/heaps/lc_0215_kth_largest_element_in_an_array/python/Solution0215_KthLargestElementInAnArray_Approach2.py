# Problem: Kth Largest Element in an Array
# Approach: simplest and fastest 🐮☀️☁️
# Source: https://leetcode.com/problems/kth-largest-element-in-an-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0215_KthLargestElementInAnArray_Approach2:
    def findKthLargest(self, nums: List[int], k: int) -> int:
        minheap = []
        for i in nums:
            heapq.heappush(minheap, i)
            if len(minheap) > k:
                heapq.heappop(minheap)
        return minheap[0]
