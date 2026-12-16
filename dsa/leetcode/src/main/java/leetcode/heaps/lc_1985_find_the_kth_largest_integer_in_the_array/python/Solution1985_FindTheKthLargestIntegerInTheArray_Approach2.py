# Problem: Find the Kth Largest Integer in the Array
# Approach: NeetCode Python
# Source: https://leetcode.com/problems/find-the-kth-largest-integer-in-the-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1985_FindTheKthLargestIntegerInTheArray_Approach2:
    def kthLargestNumber(self, nums: List[str], k: int) -> str:
        maxHeap = [-int(n) for n in nums]
        heapq.heapify(maxHeap)
        while k>1:
            heapq.heappop(maxHeap)
            k-=1
        return str(-maxHeap[0])
