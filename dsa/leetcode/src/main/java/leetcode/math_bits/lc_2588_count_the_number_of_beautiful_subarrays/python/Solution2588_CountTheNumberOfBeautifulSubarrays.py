# Problem: Count the Number of Beautiful Subarrays
# Approach: 🚀 Count Beautiful Subarrays using Prefix XOR + HashMap | Java  C++  Python 
# Source: https://leetcode.com/problems/count-the-number-of-beautiful-subarrays/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2588_CountTheNumberOfBeautifulSubarrays:
    def beautifulSubarrays(self, nums):
        mp = {0: 1}
        presum = 0
        count = 0

        for x in nums:
            presum ^= x

            y = mp.get(presum, 0)
            count += y

            mp[presum] = y + 1

        return count
