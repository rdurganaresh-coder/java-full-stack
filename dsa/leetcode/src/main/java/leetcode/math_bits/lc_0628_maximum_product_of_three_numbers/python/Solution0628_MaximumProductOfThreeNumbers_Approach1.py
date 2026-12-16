# Problem: Maximum Product of Three Numbers
# Approach: Clean ✅ | Simple ✨ | Beats 💯% | 2-Liner 📝| Easy to Understand 💡 
# Source: https://leetcode.com/problems/maximum-product-of-three-numbers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0628_MaximumProductOfThreeNumbers_Approach1(object):
    def maximumProduct(self, nums):
        nums.sort()
        return max(nums[-1]*nums[-2]*nums[-3], nums[-1]*nums[0]*nums[1])
