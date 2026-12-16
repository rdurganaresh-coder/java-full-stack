# Problem: Transform Array by Parity
# Approach: Python3 ||  constant space  || T/S: 99% / 86%
# Source: https://leetcode.com/problems/transform-array-by-parity/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3467_TransformArrayByParity_Approach1:
    def transformArray(self, nums: List[int]) -> List[int]:

        n, ptr = len(nums), 0

        for num in nums:                # Write zeros
            if num%2 == 0:
                nums[ptr] = 0
                ptr+= 1

        for i in range(ptr, n):         # Fill in remainder
            nums[i] = 1                 # of nums with ones

        return nums
