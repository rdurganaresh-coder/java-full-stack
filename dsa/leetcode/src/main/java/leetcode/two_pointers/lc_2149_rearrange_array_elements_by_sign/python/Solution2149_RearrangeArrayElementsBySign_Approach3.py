# Problem: Rearrange Array Elements by Sign
# Approach: 【Video】Do you know this Python code? See Bonus code.
# Source: https://leetcode.com/problems/rearrange-array-elements-by-sign/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2149_RearrangeArrayElementsBySign_Approach3:
    def rearrangeArray(self, nums: List[int]) -> List[int]:
        pi = 0
        ni = 1
        res = [0] * len(nums)

        for n in nums:
            if n > 0:
                res[pi] = n
                pi += 2
            else:
                res[ni] = n
                ni += 2

        return res
