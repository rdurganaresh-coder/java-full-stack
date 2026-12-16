# Problem: Find Minimum in Rotated Sorted Array II
# Approach: ✅100% 0ms |🔥8 LINER CODE🔥| proof | Easy MAHIYA se SHAVA| JAVA | C++| Py3 | JS | PHP | All in ONE ✅
# Source: https://leetcode.com/problems/find-minimum-in-rotated-sorted-array-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


# Use two divide (/) to get floor/integer value after division
class Solution0154_FindMinimumInRotatedSortedArrayIi_Approach2:
    def findMin(self, nums: List[int]) -> int:
        s , e = 0 , len (nums) - 1 
        while s < e :
            m = s + (e - s ) // 2 
            if nums[m] == nums[s] and nums[m] == nums[e] :
                s += 1
                e -= 1
            elif nums[m] <= nums[e] :  e = m 
            else  :      s = m + 1 
        return nums [s]
