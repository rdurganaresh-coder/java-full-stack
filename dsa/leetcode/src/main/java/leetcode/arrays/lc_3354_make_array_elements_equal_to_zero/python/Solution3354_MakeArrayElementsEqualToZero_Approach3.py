# Problem: Make Array Elements Equal to Zero
# Approach: Prefix sum + equal_range |beats 100%
# Source: https://leetcode.com/problems/make-array-elements-equal-to-zero/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3354_MakeArrayElementsEqualToZero_Approach3:
    def countValidSelections(self, nums: List[int]) -> int:
        prefix, cnt=0, 0
        Sum=sum(nums)
        for x in nums:
            prefix+=x
            if x==0:
                cnt+=2*(2*prefix==Sum)
                cnt+=(abs(2*prefix-Sum)==1)
        return cnt
