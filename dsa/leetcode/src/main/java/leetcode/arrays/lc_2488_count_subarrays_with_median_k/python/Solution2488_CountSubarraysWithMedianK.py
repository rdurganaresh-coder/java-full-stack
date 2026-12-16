# Problem: Count Subarrays With Median K
# Approach: Python 3   |||   7 lines,  w/ example   ||   T/S: 62% / 99%
# Source: https://leetcode.com/problems/count-subarrays-with-median-k/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2488_CountSubarraysWithMedianK:
    def countSubarrays(self, nums: List[int], k: int) -> int:

        d, iMed = defaultdict(int), nums.index(k)   #  Ex:  [3, 2, 1, 4, 5]   k = 4
        ans, diff, d[0] = 0, 0, 1
                                                    #   i     n    diff   ans      d
        for i, n in enumerate(nums):                #  ––––  ––––  ––––  ––––   ––––
                                                    #   0     3     -1     0    {0: 1, -1: 1}
            diff+= (n>k) - (n<k)                    #   1     2     -2     0    {0: 1, -1: 1, -2: 1}
                                                    #   2     1     -3     0    {0: 1, -1: 1, -2: 1, -3: 1}
            if i < iMed: d[diff]+= 1                #   3     4     -3     1    {0: 1, -1: 1, -2: 1, -3: 1, -4: 0}
                                                    #   4     5     -2     3    {0: 1, -1: 1, -2: 1, -3: 1, -4: 0}
            else: ans += (d[diff] + d[diff-1])      #                      |
                                                    #                    return 3
        return ans
