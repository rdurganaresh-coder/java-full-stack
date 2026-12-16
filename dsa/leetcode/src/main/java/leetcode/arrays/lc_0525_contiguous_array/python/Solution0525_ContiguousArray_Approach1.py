# Problem: Contiguous Array
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/contiguous-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0525_ContiguousArray_Approach1:
    def findMaxLength(self, nums: List[int]) -> int:
        dic = {}
        dic[0] = -1
        ans = 0
        count = 0

        for i in range(len(nums)):
            if nums[i] == 1:
                count += 1
            else:
                count -= 1

            if count in dic:
                ans = max(ans, i - dic[count])
            else:
                dic[count] = i

        return ans
