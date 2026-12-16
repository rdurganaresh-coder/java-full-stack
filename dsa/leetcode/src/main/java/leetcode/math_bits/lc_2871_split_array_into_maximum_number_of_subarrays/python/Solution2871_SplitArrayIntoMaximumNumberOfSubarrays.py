# Problem: Split Array Into Maximum Number of Subarrays
# Approach: Monotonic Decreasing Function(And) property. All test cases passed.
# Source: https://leetcode.com/problems/split-array-into-maximum-number-of-subarrays/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2871_SplitArrayIntoMaximumNumberOfSubarrays:
    def maxSubarrays(self, nums: List[int]) -> int:
        target=nums[0]
        for i in nums:
            target=target & i

        if target>0:
            return 1
        count=0
        current_and=-1
        for x in nums:
            if current_and==-1:
                current_and=x
            else:
                current_and = current_and & x    

            if current_and==0:
                count+=1
                current_and=-1
        return count
