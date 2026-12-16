# Problem: Transformed Array
# Approach: My sample code->1 liner vs In-place|beats 100%
# Source: https://leetcode.com/problems/transformed-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3379_TransformedArray_Approach3:
    def constructTransformedArray(self, nums: List[int]) -> List[int]:
        return [nums[(i+nums[i])%len(nums)] for i  in range(len(nums))]
